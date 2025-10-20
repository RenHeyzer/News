package com.example.news.presentation.ui.fragments.topheadlines

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.paging.PagingData
import com.example.news.base.BaseViewModel
import com.example.news.domain.models.Everything
import com.example.news.domain.usecases.GetTopHeadlinesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TopHeadlinesViewModel @Inject constructor(
    private val getTopHeadlinesUseCase: GetTopHeadlinesUseCase
) : BaseViewModel() {

    private val _newsState = MutableLiveData(PagingData.empty<Everything>())
    val newsState: LiveData<PagingData<Everything>> = _newsState

    init {
        getTopHeadlinesUseCase.execute().collectFlowAsPaging(_newsState)
    }
}