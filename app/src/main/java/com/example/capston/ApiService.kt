package com.example.capston

import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

// 1. 서버가 우리에게 돌려줄 답장(결과)의 형태를 미리 만들어 둡니다.
data class AnalysisResponse(
    val bodyType: String,  // 예: "모래시계형", "역삼각형"
    val confidence: Double, // AI의 확신도 (예: 95.5%)
    val message: String     // 추천 코멘트
)

// 2. 서버에 어떤 요청을 보낼지 정의합니다.
interface ApiService {

    // 사진 파일을 Node.js 서버의 '/analyze' 주소로 전송(POST)합니다.
    @Multipart
    @POST("analyze")
    fun uploadImage(
        @Part image: MultipartBody.Part
    ): Call<AnalysisResponse>

}