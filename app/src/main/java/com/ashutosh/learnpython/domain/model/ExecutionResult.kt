package com.ashutosh.learnpython.domain.model

data class ExecutionResult(
    val isSuccess: Boolean,
    val output: String = "",
    val error: String = "",
    val executionTimeMs: Long = 0
) {
    companion object {
        fun success(output: String, executionTime: Long = 0) = ExecutionResult(
            isSuccess = true,
            output = output,
            executionTimeMs = executionTime
        )
        
        fun error(errorMessage: String) = ExecutionResult(
            isSuccess = false,
            error = errorMessage
        )
    }
}
