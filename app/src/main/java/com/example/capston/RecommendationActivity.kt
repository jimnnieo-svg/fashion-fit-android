package com.example.capston

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RecommendationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recommendation)

        // 만약 ResultActivity에서 결과를 받아오거나 변경하고 싶을 때 확장 가능합니다.
        val bodyType = intent.getStringExtra("body_type") ?: "모래시계형"

        val tvRecommendTitle = findViewById<TextView>(R.id.tvRecommendTitle)
        tvRecommendTitle.text = "지민님의 [${bodyType}]\n체형에 맞춘 스타일 제안"

        // 1. 좌측 상단 뒤로가기 버튼 누르면 홈으로
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // 2. 하단 네비게이션 바 '홈' 누르면 홈으로 돌아가기
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // 3. 하단 네비게이션 바 '옷장' 클릭 시 이동
        findViewById<LinearLayout>(R.id.navCloset)?.setOnClickListener {
            val intent = Intent(this, ClosetActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 4. 하단 네비게이션 바 '마이페이지' 누르면 이동
        findViewById<LinearLayout>(R.id.navMyPage).setOnClickListener {
            val intent = Intent(this, MyPageActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}