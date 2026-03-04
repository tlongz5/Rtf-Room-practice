package com.example.rtfroom.bai1

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiImpl:ApiService {
    val apiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
    override suspend fun getTodos(): List<TodoItem> {
        return try {
            apiService.getTodos()
        }catch (_:Exception){
            emptyList()
        }
    }
}