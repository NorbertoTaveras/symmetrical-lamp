package com.norbertotaveras.rm_android.data.repository

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

internal suspend fun <T> repositoryResult(
    dispatcher: CoroutineDispatcher,
    block: suspend () -> T,
): Result<T> {
    return try {
        Result.success(withContext(dispatcher) { block() })
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (error: Exception) {
        Result.failure(error)
    }
}
