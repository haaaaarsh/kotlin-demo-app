package com.harshvardhan.kotlindemoapp.data.repo

import com.harshvardhan.kotlindemoapp.data.local.ItemDao
import com.harshvardhan.kotlindemoapp.data.local.ItemEntity
import com.harshvardhan.kotlindemoapp.data.remote.ApiService
import com.harshvardhan.kotlindemoapp.domain.model.DemoItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class DemoRepository @Inject constructor(
    private val api: ApiService,
    private val dao: ItemDao
) {
    suspend fun getItems(): List<DemoItem> = withContext(Dispatchers.IO) {
        // Remove try/catch here so failures surface
        val remote = api.getItems()
        if (remote.isNotEmpty()) {
            dao.upsertAll(remote.map {
                ItemEntity(
                    id = it.id.toString(),
                    title = it.title,
                    subtitle = it.body
                )
            })
        }
        dao.getAll().map { DemoItem(it.id, it.title, it.subtitle) }
    }
}
