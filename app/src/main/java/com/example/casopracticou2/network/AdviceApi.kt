package com.example.casopracticou2.network

import retrofit2.http.GET

interface AdviceApi {

    @GET("advice")

    suspend fun getAdvice(): AdviceResponse

}