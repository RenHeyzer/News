package com.example.news.data.repositories

import androidx.paging.map
import com.example.news.base.BaseRepository
import com.example.news.data.network.api.TopHeadlinesApiService
import com.example.news.data.network.dtos.toEverything
import com.example.news.data.network.dtos.toResponse
import com.example.news.data.paging.sources.EverythingPagingSource
import com.example.news.domain.repositories.TopHeadlinesRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TopHeadlinesRepositoryImpl @Inject constructor(
    private val apiService: TopHeadlinesApiService
) : BaseRepository(), TopHeadlinesRepository {

    override fun getTopHeadlines() = doPagingRequest(
        pagingSource = EverythingPagingSource {
            apiService.getTopHeadlines(it)
        },
        pageSize = 20
    ).map { pagingData ->
        pagingData.map {
            it.toEverything()
        }
    }
}