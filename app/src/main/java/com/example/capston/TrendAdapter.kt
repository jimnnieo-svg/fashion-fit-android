package com.example.capston

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 리스트에 들어갈 데이터 (제목, 배경색)
data class TrendItem(val title: String, val bgColor: String)

class TrendAdapter(private val itemList: List<TrendItem>) :
    RecyclerView.Adapter<TrendAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTrendTitle: TextView = view.findViewById(R.id.tvTrendTitle)
        val flBackground: FrameLayout = view.findViewById(R.id.flBackground)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_trend, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = itemList[position]
        holder.tvTrendTitle.text = item.title
        // 문자열로 된 색상코드("#B2DFDB" 등)를 실제 색상으로 변환해서 배경에 적용
        holder.flBackground.setBackgroundColor(Color.parseColor(item.bgColor))
    }

    override fun getItemCount(): Int = itemList.size
}