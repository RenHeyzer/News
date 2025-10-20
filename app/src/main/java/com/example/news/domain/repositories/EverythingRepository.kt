package com.example.news.domain.repositories

import androidx.paging.PagingData
import com.example.news.common.resource.Resource
import com.example.news.domain.models.Everything
import kotlinx.coroutines.flow.Flow

interface EverythingRepository {

    fun getEverything(): Flow<PagingData<Everything>>
}