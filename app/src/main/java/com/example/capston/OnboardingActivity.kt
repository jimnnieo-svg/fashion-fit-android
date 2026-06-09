package com.example.capston

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class OnboardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        // '시작하기' 버튼을 누르면 메인 화면(홈)으로 이동합니다.
        findViewById<MaterialButton>(R.id.btnStart).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // 뒤로 가기 눌러도 다시 온보딩이 안 나오게 현재 화면 종료!
        }

        // '로그인' 텍스트 클릭 시 동작 (일단은 메인으로 넘어가게 연결해 두었습니다)
        findViewById<TextView>(R.id.btnLogin).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}