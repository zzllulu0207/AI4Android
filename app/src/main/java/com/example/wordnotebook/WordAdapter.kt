package com.example.wordnotebook

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * 单词列表适配器
 */
class WordAdapter(
    private var wordList: List<Word>,
    private val onStatusClick: (Word, Int) -> Unit,  // 状态按钮点击回调
    private val onDeleteClick: (Word) -> Unit  // 删除按钮点击回调
) : RecyclerView.Adapter<WordAdapter.WordViewHolder>() {

    /**
     * 更新单词列表数据
     */
    fun updateWords(words: List<Word>) {
        this.wordList = words
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_word, parent, false)
        return WordViewHolder(view)
    }

    override fun onBindViewHolder(holder: WordViewHolder, position: Int) {
        val word = wordList[position]
        holder.bind(word)
    }

    override fun getItemCount(): Int = wordList.size

    /**
     * ViewHolder类
     */
    inner class WordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvWord: TextView = itemView.findViewById(R.id.tvWord)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        private val btnStatus: Button = itemView.findViewById(R.id.btnStatus)
        private val btnDelete: Button = itemView.findViewById(R.id.btnDelete)

        fun bind(word: Word) {
            tvWord.text = word.word
            tvStatus.text = Word.getStatusText(word.status)
            
            // 更新状态按钮文字
            val nextStatus = (word.status + 1) % 4
            btnStatus.text = "设为${Word.getStatusText(nextStatus)}"

            // 状态按钮点击事件
            btnStatus.setOnClickListener {
                val nextStatus = (word.status + 1) % 4
                onStatusClick(word, nextStatus)
            }

            // 删除按钮点击事件
            btnDelete.setOnClickListener {
                onDeleteClick(word)
            }
        }
    }
}
