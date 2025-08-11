package com.example.latihanparsingapipublik.network

import com.example.latihanparsingapipublik.model.ResponseUser
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("api/users")
    fun getListUsers(
        @Query("page") page: String,
        @Header("x-api-key") apiKey: String
    ): Call<ResponseUser>
}
