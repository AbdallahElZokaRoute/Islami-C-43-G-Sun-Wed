package com.route.islamic43gsunwed.network

import com.route.islamic43gsunwed.fragments.radio.model.RadioResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    @GET("radios")
    suspend fun getRadios(
        @Query("language") language: String = "eng"
    ): Response<RadioResponse>
}