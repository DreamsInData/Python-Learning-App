package com.ashutosh.learnpython.utils

import kotlinx.coroutines.delay
import kotlin.math.pow
import kotlin.random.Random

class RetryHelper {
    companion object {
        private const val DEFAULT_MAX_RETRIES = 3
        private const val DEFAULT_INITIAL_DELAY = 1000L
        private const val DEFAULT_MAX_DELAY = 30000L
        private const val DEFAULT_MULTIPLIER = 2.0

        suspend fun <T> retryWithExponentialBackoff(
            maxRetries: Int = DEFAULT_MAX_RETRIES,
            initialDelay: Long = DEFAULT_INITIAL_DELAY,
            maxDelay: Long = DEFAULT_MAX_DELAY,
            multiplier: Double = DEFAULT_MULTIPLIER,
            shouldRetry: (Exception) -> Boolean = { true },
            block: suspend () -> T
        ): T {
            var currentDelay = initialDelay
            var lastException: Exception? = null

            repeat(maxRetries) { attempt ->
                try {
                    return block()
                } catch (e: Exception) {
                    lastException = e
                    
                    if (!shouldRetry(e) || attempt == maxRetries - 1) {
                        throw e
                    }

                    // Add jitter to prevent thundering herd
                    val jitter = Random.nextLong(0, currentDelay / 4)
                    val delayWithJitter = currentDelay + jitter
                    
                    delay(delayWithJitter)
                    
                    // Calculate next delay with exponential backoff
                    currentDelay = (currentDelay * multiplier).toLong().coerceAtMost(maxDelay)
                }
            }

            throw lastException ?: Exception("Max retries exceeded")
        }

        suspend fun <T> retryWithLinearBackoff(
            maxRetries: Int = DEFAULT_MAX_RETRIES,
            delay: Long = DEFAULT_INITIAL_DELAY,
            shouldRetry: (Exception) -> Boolean = { true },
            block: suspend () -> T
        ): T {
            var lastException: Exception? = null

            repeat(maxRetries) { attempt ->
                try {
                    return block()
                } catch (e: Exception) {
                    lastException = e
                    
                    if (!shouldRetry(e) || attempt == maxRetries - 1) {
                        throw e
                    }

                    delay(delay * (attempt + 1))
                }
            }

            throw lastException ?: Exception("Max retries exceeded")
        }

        suspend fun <T> retryWithFixedDelay(
            maxRetries: Int = DEFAULT_MAX_RETRIES,
            delay: Long = DEFAULT_INITIAL_DELAY,
            shouldRetry: (Exception) -> Boolean = { true },
            block: suspend () -> T
        ): T {
            var lastException: Exception? = null

            repeat(maxRetries) { attempt ->
                try {
                    return block()
                } catch (e: Exception) {
                    lastException = e
                    
                    if (!shouldRetry(e) || attempt == maxRetries - 1) {
                        throw e
                    }

                    delay(delay)
                }
            }

            throw lastException ?: Exception("Max retries exceeded")
        }

        // Circuit breaker pattern implementation
        class CircuitBreaker(
            private val failureThreshold: Int = 5,
            private val recoveryTimeoutMs: Long = 30000L,
            private val monitoringPeriodMs: Long = 60000L
        ) {
            private var failures = 0
            private var lastFailureTime = 0L
            private var state = CircuitBreakerState.CLOSED

            suspend fun <T> execute(block: suspend () -> T): T {
                when (state) {
                    CircuitBreakerState.OPEN -> {
                        if (System.currentTimeMillis() - lastFailureTime >= recoveryTimeoutMs) {
                            state = CircuitBreakerState.HALF_OPEN
                        } else {
                            throw Exception("Circuit breaker is OPEN")
                        }
                    }
                    CircuitBreakerState.HALF_OPEN -> {
                        // Try one request to see if service has recovered
                    }
                    CircuitBreakerState.CLOSED -> {
                        // Normal operation
                    }
                }

                return try {
                    val result = block()
                    onSuccess()
                    result
                } catch (e: Exception) {
                    onFailure()
                    throw e
                }
            }

            private fun onSuccess() {
                failures = 0
                state = CircuitBreakerState.CLOSED
            }

            private fun onFailure() {
                failures++
                lastFailureTime = System.currentTimeMillis()
                
                if (failures >= failureThreshold) {
                    state = CircuitBreakerState.OPEN
                }
            }

            enum class CircuitBreakerState {
                CLOSED, OPEN, HALF_OPEN
            }
        }

        // Predefined retry conditions
        val networkErrorRetry: (Exception) -> Boolean = { exception ->
            when (exception) {
                is java.net.SocketTimeoutException -> true
                is java.net.UnknownHostException -> true
                is java.io.IOException -> true
                else -> false
            }
        }

        val serverErrorRetry: (Exception) -> Boolean = { exception ->
            when (exception) {
                is retrofit2.HttpException -> exception.code() >= 500
                else -> networkErrorRetry(exception)
            }
        }

        val authErrorNoRetry: (Exception) -> Boolean = { exception ->
            when (exception) {
                is retrofit2.HttpException -> exception.code() !in 401..403
                else -> networkErrorRetry(exception)
            }
        }
    }
}
