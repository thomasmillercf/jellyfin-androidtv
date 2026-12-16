package org.jellyfin.androidtv.auth.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.jellyfin.androidtv.util.sdk.forUser
import org.jellyfin.sdk.Jellyfin
import org.jellyfin.sdk.api.client.exception.ApiClientException
import org.jellyfin.sdk.api.client.exception.InvalidStatusException
import org.jellyfin.sdk.api.client.extensions.get
import org.jellyfin.sdk.api.client.extensions.post
import org.jellyfin.sdk.model.DeviceInfo
import timber.log.Timber
import java.util.UUID

enum class ServerPinResult {
	CORRECT,
	INCORRECT,
	LOCKED_OUT,
	NOT_SET,
	UNAVAILABLE,
}

/**
 * Reads and checks a profile PIN kept on the server. The PIN never signs in: every call uses the
 * access token the app already holds for that user.
 */
interface ServerPinApi {
	/** Returns null when the answer is unknown, for example when the server can't be reached. */
	suspend fun hasPin(address: String, userId: UUID, accessToken: String): Boolean?
	suspend fun verifyPin(address: String, userId: UUID, accessToken: String, pin: String): ServerPinResult
}

class ServerPinApiImpl(
	private val jellyfin: Jellyfin,
	private val defaultDeviceInfo: DeviceInfo,
) : ServerPinApi {
	private companion object {
		const val STATUS_BAD_REQUEST = 400
		const val STATUS_FORBIDDEN = 403
		const val STATUS_NOT_FOUND = 404
		const val STATUS_METHOD_NOT_ALLOWED = 405
		const val STATUS_TOO_MANY_REQUESTS = 429
	}

	@Serializable
	private data class PinStatus(@SerialName("HasPin") val hasPin: Boolean)

	@Serializable
	private data class VerifyPin(@SerialName("Pin") val pin: String)

	private fun createApi(address: String, userId: UUID, accessToken: String) =
		jellyfin.createApi(address, accessToken, deviceInfo = defaultDeviceInfo.forUser(userId))

	override suspend fun hasPin(address: String, userId: UUID, accessToken: String): Boolean? = withContext(Dispatchers.IO) {
		try {
			createApi(address, userId, accessToken).get<PinStatus>("/Users/Pin").content.hasPin
		} catch (err: InvalidStatusException) {
			// Servers without profile PINs don't have the endpoint. Any other error leaves the lock as it was.
			if (err.status in setOf(STATUS_BAD_REQUEST, STATUS_NOT_FOUND, STATUS_METHOD_NOT_ALLOWED)) false
			else null.also { Timber.w(err, "Unable to read the profile PIN status") }
		} catch (err: ApiClientException) {
			Timber.w(err, "Unable to read the profile PIN status")
			null
		}
	}

	override suspend fun verifyPin(address: String, userId: UUID, accessToken: String, pin: String) = withContext(Dispatchers.IO) {
		try {
			createApi(address, userId, accessToken).post<Unit>("/Users/Pin/Verify", requestBody = VerifyPin(pin))
			ServerPinResult.CORRECT
		} catch (err: InvalidStatusException) {
			when (err.status) {
				STATUS_FORBIDDEN -> ServerPinResult.INCORRECT
				STATUS_NOT_FOUND -> ServerPinResult.NOT_SET
				STATUS_TOO_MANY_REQUESTS -> ServerPinResult.LOCKED_OUT
				else -> ServerPinResult.UNAVAILABLE
			}
		} catch (err: ApiClientException) {
			Timber.w(err, "Unable to check the profile PIN")
			ServerPinResult.UNAVAILABLE
		}
	}
}
