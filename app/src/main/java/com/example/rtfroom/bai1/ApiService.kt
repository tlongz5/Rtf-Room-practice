package com.example.rtfroom.bai1

import retrofit2.http.GET

interface ApiService {
    @GET("todos")
    suspend fun getTodos(): List<TodoItem>
}
