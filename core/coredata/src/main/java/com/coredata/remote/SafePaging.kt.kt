package com.coredata.remote

import android.util.Log
import androidx.paging.PagingSource
import com.coredomain.entity.BaseResponse
import com.coredomain.entity.Pagination
import com.coredomain.util.NetworkExceptions
import com.coredomain.util.ResponseStatusConstants
import retrofit2.HttpException
import java.io.IOException

fun <T : Any> handlePagingResponse(
    pageIndex: Int,
    response: BaseResponse<*>,
    list: List<T>?,
    pagination: Pagination?
): PagingSource.LoadResult<Int, T> {

    return try {
        val nextKey = if (pageIndex == pagination?.totalPages) {
            null
        } else {
            // By default, initial load size = 3 * NETWORK PAGE SIZE
            // ensure we're not requesting duplicating items at the 2nd request
            pageIndex + 1
        }

        when (response.key) {

            ResponseStatusConstants.SUCCESS -> {
                PagingSource.LoadResult.Page(
                    data = list!!,
                    prevKey = if (pageIndex == 1) null else pageIndex,
                    nextKey = nextKey
                )
            }

            ResponseStatusConstants.UN_AUTH, ResponseStatusConstants.BLOCK -> {
                PagingSource.LoadResult.Error(NetworkExceptions.AuthorizationException)
            }

            else -> {
                return PagingSource.LoadResult.Error(NetworkExceptions.UnknownException)
            }
        }

    } catch (exception: IOException) {
        Log.i("networkError", "handlePostsAdsPagingResponse:IOException ")
        return PagingSource.LoadResult.Error(NetworkExceptions.ConnectionException)
    } catch (exception: HttpException) {
        Log.i("networkError", "handlePostsAdsPagingResponse:HttpException ")
        return PagingSource.LoadResult.Error(exception)
    } catch (exception: Exception) {
        Log.i("networkError", "handlePostsAdsPagingResponse:Exception ")
        return PagingSource.LoadResult.Error(exception)
    }
}
