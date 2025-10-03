package com.coredata.entity

import kotlinx.serialization.Serializable

//import androidx.room.*
//
//
//@Entity
//data class UserEntity(
//    @PrimaryKey var brandTypeId: String,
//    @ColumnInfo(name = "brandId") val brandId: String,
//    @ColumnInfo(name = "name") val name: String,
//    @ColumnInfo(name = "simScreen") var simScreen: String,
//    @ColumnInfo(name = "simGlass") var simGlass: String,
//    @ColumnInfo(name = "simCover") var simCover: String,
//)
//


@Serializable
data class ErrorResponse(
    val success: Boolean? = null,
    val code: Int? = null,
    val message: String? = null,
    val data: String? = null
)