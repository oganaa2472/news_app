package com.example.newsapp.retrofit

import retrofit2.http.GET
// course section watch it
interface ApiService {
    @GET("posts")
    suspend fun getPosts() : List<Post>
}