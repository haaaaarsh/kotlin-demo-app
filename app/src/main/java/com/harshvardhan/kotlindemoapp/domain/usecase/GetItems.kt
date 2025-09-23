package com.harshvardhan.kotlindemoapp.domain.usecase

import com.harshvardhan.kotlindemoapp.domain.model.DemoItem
import com.harshvardhan.kotlindemoapp.data.repo.DemoRepository
import javax.inject.Inject

class GetItems @Inject constructor(
    private val repo: DemoRepository
) {
    suspend operator fun invoke(): List<DemoItem> = repo.getItems()
}
