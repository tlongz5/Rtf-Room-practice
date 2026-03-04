package com.example.rtfroom.bai2

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ProductApi : ProductService {
    val apiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://fakestoreapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductService::class.java)
    }
    override suspend fun getProduct(): Response<List<ProductDTO>> {
        return apiService.getProduct()
    }
}