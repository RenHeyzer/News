package com.example.news.data.repositories

import androidx.paging.map
import com.example.news.base.BaseRepository
import com.example.news.data.network.api.EverythingApiService
import com.example.news.data.network.dtos.toEverything
import com.example.news.data.network.dtos.toResponse
import com.example.news.data.paging.sources.EverythingPagingSource
import com.example.news.domain.repositories.EverythingRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class EverythingRepositoryImpl
@Inject constructor(
    private val apiService: EverythingApiService
) : BaseRepository(), EverythingRepository {

    override fun getEverything() = doPagingRequest(
        pagingSource = EverythingPagingSource {
            apiService.getEverything(it)
        },
        pageSize = 20
    ).map { pagingData ->
        pagingData.map {
            it.toEverything()
        }
    }
}