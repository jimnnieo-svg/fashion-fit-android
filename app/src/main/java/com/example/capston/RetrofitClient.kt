package com.example.capston

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // 🌟 나중에 우리가 띄울 Node.js 서버의 주소입니다.
    // 가상 스마트폰(에뮬레이터)에서 내 컴퓨터 서버에 접속할 때는 보통 10.0.2.2를 씁니다.
    private const val BASE_URL = "http://10.0.2.2:3000/"

    val instance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}