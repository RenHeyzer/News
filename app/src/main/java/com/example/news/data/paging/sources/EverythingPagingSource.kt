package com.example.news.data.paging.sources

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.news.data.network.dtos.EverythingDto
import com.example.news.data.network.dtos.NewsResponseDto
import retrofit2.HttpException
import java.io.IOException

class EverythingPagingSource(
    private val request: suspend (page: Int) -> NewsResponseDto<EverythingDto>
) : PagingSource<Int, EverythingDto>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, EverythingDto> {
        return try {
            val page = params.key ?: 1
            LoadResult.Page(
                data = requireNotNull(request(page).articles) { "Articles is null!" },
                prevKey = null,
                nextKey = page + 1
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (http: HttpException) {
            LoadResult.Error(http)
        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, EverythingDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}