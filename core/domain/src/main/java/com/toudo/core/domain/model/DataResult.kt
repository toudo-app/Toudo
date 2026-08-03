package com.toudo.core.domain.model

sealed class DataResult<out T> {
    data class Success<T>(val data: T) : DataResult<T>()
    data class Error<T>(val data: T? = null, val exception: Exception? = null, val message: String? = null) : DataResult<Nothing>()
}

inline fun <T, R> DataResult<T>.map(transform: (T) -> R): DataResult<R> {
    return when (this) {
        is DataResult.Success -> {
            DataResult.Success(transform(this.data))
        }
        is DataResult.Error<*> -> {
            // Instead of returning 'this', we create a new Error
            // of type R using the existing exception.
            DataResult.Error<R>(exception = this.exception)
        }
    }
}