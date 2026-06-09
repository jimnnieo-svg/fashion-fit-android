package com.example.capston

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // 사진 설정
        val imageUriString = intent.getStringExtra("image_uri")
        if (imageUriString != null) {
            findViewById<ImageView>(R.id.ivAnalyzedPhoto).setImageURI(Uri.parse(imageUriString))
        }

        // 분석 결과 데이터 삽입
        setupRow(R.id.rowType, "체형 유형", "슬림형")
        setupRow(R.id.rowShoulder, "어깨 너비", "보통")
        setupRow(R.id.rowBodyFat, "체지방률", "낮음")
        setupRow(R.id.rowStyle, "추천 스타일", "슬림핏, 미니멀룩")

        // 홈으로 이동 버튼
        findViewById<Button>(R.id.btnGoHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    // 각 행의 라벨과 값을 설정하는 함수
    private fun setupRow(rowId: Int, label: String, value: String) {
        val row = findViewById<View>(rowId)
        row.findViewById<TextView>(R.id.tvLabel).text = label
        row.findViewById<TextView>(R.id.tvValue).text = value
    }
}