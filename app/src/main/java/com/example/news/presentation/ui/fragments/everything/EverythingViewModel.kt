package com.example.news.presentation.ui.fragments.everything

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.paging.PagingData
import com.example.news.base.BaseViewModel
import com.example.news.domain.models.Everything
import com.example.news.domain.usecases.GetEverythingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EverythingViewModel @Inject constructor(
    private val getEverythingUseCase: GetEverythingUseCase
) : BaseViewModel() {

    private val _newsState = MutableLiveData(PagingData.empty<Everything>())
    val newsState: LiveData<PagingData<Everything>> = _newsState

    init {
        getEverythingUseCase.execute().collectFlowAsPaging(_newsState)
    }
}