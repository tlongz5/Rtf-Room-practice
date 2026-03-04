package com.example.rtfroom.bai2

import retrofit2.Response
import retrofit2.http.GET

interface ProductService {
    @GET("products")
    suspend fun getProduct(): Response<List<ProductDTO>>
}