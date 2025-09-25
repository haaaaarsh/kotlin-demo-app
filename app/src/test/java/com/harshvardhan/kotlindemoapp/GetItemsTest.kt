package com.harshvardhan.kotlindemoapp

import com.harshvardhan.kotlindemoapp.data.repo.DemoRepository
import com.harshvardhan.kotlindemoapp.domain.usecase.GetItems
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test

class GetItemsTest {
    @Test
    fun `invoke returns list (placeholder)`() = runBlocking {
        val repo = mockk<DemoRepository>()
        coEvery { repo.getItems() } returns emptyList()
        val useCase = GetItems(repo)
        val result = useCase()
        assertTrue(result.isEmpty())
    }
}
