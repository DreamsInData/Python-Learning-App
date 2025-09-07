package com.ashutosh.learnpython.utils

import android.content.Context
import com.ashutosh.learnpython.R
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject
import javax.inject.Singleton

sealed class AppError {
    data class NetworkError(val message: String) : AppError()
    data class ServerError(val code: Int, val message: String) : AppError()
    data class DatabaseError(val message: String) : AppError()
    data class ValidationError(val message: String) : AppError()
    data class UnknownError(val message: String) : AppError()
    data class TimeoutError(val message: String) : AppError()
    data class NoConnectionError(val message: String) : AppError()
    data class AuthenticationError(val message: String) : AppError()
}

@Singleton
class ErrorHandler @Inject constructor(
    private val context: Context
) {

    fun handleError(throwable: Throwable): AppError {
        return when (throwable) {
            is HttpException -> {
                when (throwable.code()) {
                    401 -> AppError.AuthenticationError(
                        context.getString(R.string.error_authentication_failed)
                    )
                    403 -> AppError.AuthenticationError(
                        context.getString(R.string.error_access_denied)
                    )
                    404 -> AppError.ServerError(
                        404,
                        context.getString(R.string.error_resource_not_found)
                    )
                    500 -> AppError.ServerError(
                        500,
                        context.getString(R.string.error_server_internal)
                    )
                    in 400..499 -> AppError.ServerError(
                        throwable.code(),
                        context.getString(R.string.error_client_side)
                    )
                    in 500..599 -> AppError.ServerError(
                        throwable.code(),
                        context.getString(R.string.error_server_side)
                    )
                    else -> AppError.UnknownError(
                        throwable.message ?: context.getString(R.string.error_unknown)
                    )
                }
            }
            is SocketTimeoutException -> AppError.TimeoutError(
                context.getString(R.string.error_timeout)
            )
            is UnknownHostException -> AppError.NoConnectionError(
                context.getString(R.string.error_no_connection)
            )
            is IOException -> AppError.NetworkError(
                context.getString(R.string.error_network)
            )
            is IllegalArgumentException -> AppError.ValidationError(
                throwable.message ?: context.getString(R.string.error_validation)
            )
            else -> AppError.UnknownError(
                throwable.message ?: context.getString(R.string.error_unknown)
            )
        }
    }

    fun getErrorMessage(error: AppError): String {
        return when (error) {
            is AppError.NetworkError -> error.message
            is AppError.ServerError -> "${context.getString(R.string.error_server_prefix)} ${error.message}"
            is AppError.DatabaseError -> "${context.getString(R.string.error_database_prefix)} ${error.message}"
            is AppError.ValidationError -> "${context.getString(R.string.error_validation_prefix)} ${error.message}"
            is AppError.TimeoutError -> error.message
            is AppError.NoConnectionError -> error.message
            is AppError.AuthenticationError -> error.message
            is AppError.UnknownError -> error.message
        }
    }

    fun isRetryableError(error: AppError): Boolean {
        return when (error) {
            is AppError.NetworkError -> true
            is AppError.TimeoutError -> true
            is AppError.NoConnectionError -> true
            is AppError.ServerError -> error.code >= 500
            is AppError.DatabaseError -> false
            is AppError.ValidationError -> false
            is AppError.AuthenticationError -> false
            is AppError.UnknownError -> false
        }
    }

    fun getRetryAction(error: AppError): RetryAction? {
        return if (isRetryableError(error)) {
            when (error) {
                is AppError.NetworkError -> RetryAction.RETRY_NETWORK
                is AppError.TimeoutError -> RetryAction.RETRY_WITH_DELAY
                is AppError.NoConnectionError -> RetryAction.CHECK_CONNECTION
                is AppError.ServerError -> RetryAction.RETRY_WITH_DELAY
                else -> null
            }
        } else null
    }
}

enum class RetryAction {
    RETRY_NETWORK,
    RETRY_WITH_DELAY,
    CHECK_CONNECTION,
    REFRESH_TOKEN
}

// Extension functions for easier error handling in ViewModels
fun <T> Result<T>.handleError(errorHandler: ErrorHandler): AppError? {
    return if (isFailure) {
        errorHandler.handleError(exceptionOrNull()!!)
    } else null
}

// Helper class for managing loading states
data class UiState<T>(
    val isLoading: Boolean = false,
    val data: T? = null,
    val error: AppError? = null,
    val isRefreshing: Boolean = false
) {
    val hasData: Boolean get() = data != null
    val hasError: Boolean get() = error != null
    val isIdle: Boolean get() = !isLoading && !isRefreshing
    val isSuccess: Boolean get() = hasData && !hasError && isIdle
}

// Extension functions for UiState
fun <T> UiState<T>.loading(): UiState<T> = copy(isLoading = true, error = null)
fun <T> UiState<T>.refreshing(): UiState<T> = copy(isRefreshing = true, error = null)
fun <T> UiState<T>.success(data: T): UiState<T> = copy(isLoading = false, isRefreshing = false, data = data, error = null)
fun <T> UiState<T>.error(error: AppError): UiState<T> = copy(isLoading = false, isRefreshing = false, error = error)
