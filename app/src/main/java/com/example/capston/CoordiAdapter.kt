package com.example.capston

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 데이터 클래스: 메인 화면에서 넘겨주는 글씨 데이터를 담는 통
data class CoordiItem(val text: String)

class CoordiAdapter(private val items: List<CoordiItem>) : RecyclerView.Adapter<CoordiAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // 🌟 에러의 주범 해결!
        // 이전 디자인의 tvDescription 대신, 새로 만든 tvCoordiDesc로 연결합니다.
        val tvDesc: TextView = itemView.findViewById(R.id.tvCoordiDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // 우리가 새로 만든 피그마 스타일의 item_coordi.xml 카드를 띄웁니다.
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_coordi, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // 글씨 상자는 디자인에서 숨겨뒀지만(visibility="gone"), 앱이 튕기지 않게 데이터는 조용히 넣어둡니다.
        holder.tvDesc.text = items[position].text
    }

    override fun getItemCount(): Int = items.size
}