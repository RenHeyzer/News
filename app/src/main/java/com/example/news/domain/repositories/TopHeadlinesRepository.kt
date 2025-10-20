package com.example.news.domain.repositories

import androidx.paging.PagingData
import com.example.news.domain.models.Everything
import kotlinx.coroutines.flow.Flow

interface TopHeadlinesRepository {

    fun getTopHeadlines(): Flow<PagingData<Everything>>
}