package com.example.capston

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 추천 받기 (안전 호출 ? 사용)
        findViewById<MaterialButton>(R.id.btnRecommend)?.setOnClickListener {
            startActivity(Intent(this, RecommendationActivity::class.java))
        }

        // 2. 체형 분석
        findViewById<LinearLayout>(R.id.btnBodyAnalysis)?.setOnClickListener {
            startActivity(Intent(this, AnalysisActivity::class.java))
        }

        // 3. 옷장 버튼
        findViewById<LinearLayout>(R.id.navCloset)?.setOnClickListener {
            startActivity(Intent(this, ClosetActivity::class.java))
        }

        // 4. 마이페이지
        findViewById<LinearLayout>(R.id.navMyPage)?.setOnClickListener {
            startActivity(Intent(this, MyPageActivity::class.java))
        }

        // 리사이클러뷰 연결
        val coordiData = listOf(CoordiItem(""), CoordiItem(""), CoordiItem(""))
        val rvCoordi = findViewById<RecyclerView>(R.id.rvCoordi)
        rvCoordi?.adapter = CoordiAdapter(coordiData)
    }
}