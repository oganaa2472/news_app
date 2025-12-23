package com.example.newsapp.repository

import com.example.newsapp.retrofit.Post
import com.example.newsapp.retrofit.RetrofitInstance
import retrofit2.Retrofit

class PostRepository {
    private val apiService = RetrofitInstance.api

    suspend fun getPosts():List<Post>{
        return apiService.getPosts()
    }
}