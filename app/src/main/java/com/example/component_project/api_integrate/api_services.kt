package com.example.component_project.api_integrate

import retrofit2.http.GET
import retrofit2.http.Query

import retrofit2.http.*

interface ApiService {

    // GET example
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int
    ): ProductResponse

    @GET("products/categories")
    suspend fun getCategories(): List<CategoryModel>


//     POST example
//    @POST("products/add")
//    suspend fun addProduct(
//        @Body body: AddProductRequest
//    ): Product
}

