package com.harshvardhan.kotlindemoapp.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.harshvardhan.kotlindemoapp.domain.usecase.GetItems
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

class SyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    // Pull Hilt dependencies from the Application graph at runtime
    private val getItems: GetItems by lazy {
        val entryPoint = EntryPointAccessors.fromApplication(
            applicationContext,
            WorkerEntryPoint::class.java
        )
        entryPoint.getItems()
    }

    override suspend fun doWork(): Result = try {
        getItems()      // trigger repository path
        Result.success()
    } catch (e: Exception) {
        Result.retry()
    }
}

/** Entry point to access app-scoped deps from a non-Hilt-constructed class (Worker). */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface WorkerEntryPoint {
    fun getItems(): GetItems
}
