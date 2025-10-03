package com.coredomain.entity

import kotlinx.serialization.SerialName

@kotlinx.serialization.Serializable
data class Pagination(
    @SerialName("per_page")
    val perPage: Int = 0,
    @SerialName("total")
    val total: Int = 0,
    @SerialName("total_pages")
    val totalPages: Int = 0,
    @SerialName("last_page")
    val lastPage: Int = 0,
    @SerialName("count")
    val count: Int = 0,
    @SerialName("current_page")
    val currentPage: Int = 0,
    @SerialName("next_page_url")
    val nextPageUrl: String = ""
)