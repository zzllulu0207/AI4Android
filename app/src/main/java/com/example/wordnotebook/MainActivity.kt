package com.example.wordnotebook

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

/**
 * 主Activity，负责单词笔记本的核心功能实现
 */
class MainActivity : AppCompatActivity() {

    private lateinit var etInput: TextInputEditText
    private lateinit var btnAddWords: MaterialButton
    private lateinit var btnClearAll: MaterialButton
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmptyHint: View

    private lateinit var dbHelper: WordDatabaseHelper
    private lateinit var wordAdapter: WordAdapter
    private var lastClickTime: Long = 0  // 用于防止按钮重复点击

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        initDatabase()
        initRecyclerView()
        loadWords()
    }

    /**
     * 初始化视图控件
     */
    private fun initViews() {
        etInput = findViewById(R.id.etInput)
        btnAddWords = findViewById(R.id.btnAddWords)
        btnClearAll = findViewById(R.id.btnClearAll)
        recyclerView = findViewById(R.id.recyclerView)
        tvEmptyHint = findViewById(R.id.tvEmptyHint)

        // 添加单词按钮点击事件
        btnAddWords.setOnClickListener {
            handleAddWords()
        }

        // 清空全部按钮点击事件
        btnClearAll.setOnClickListener {
            handleClearAll()
        }
    }

    /**
     * 初始化数据库
     */
    private fun initDatabase() {
        dbHelper = WordDatabaseHelper(this)
    }

    /**
     * 初始化RecyclerView
     */
    private fun initRecyclerView() {
        wordAdapter = WordAdapter(
            emptyList(),
            onStatusClick = { word, newStatus ->
                handleUpdateStatus(word, newStatus)
            },
            onDeleteClick = { word ->
                handleDeleteWord(word)
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = wordAdapter
    }

    /**
     * 处理添加单词操作
     */
    private fun handleAddWords() {
        // 防止重复点击
        if (!isClickValid()) return

        val inputText = etInput.text?.toString()?.trim() ?: ""
        
        // 输入合法性校验
        if (TextUtils.isEmpty(inputText)) {
            Toast.makeText(this, "请输入英文文字", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            // 提取所有单词（使用正则表达式提取英文单词）
            val words = extractWords(inputText)
            
            if (words.isEmpty()) {
                Toast.makeText(this, "未能从输入文字中提取到单词", Toast.LENGTH_SHORT).show()
                return
            }

            // 批量插入数据库
            val successCount = dbHelper.insertWords(words)
            
            if (successCount > 0) {
                Toast.makeText(
                    this,
                    "成功添加 $successCount 个单词",
                    Toast.LENGTH_SHORT
                ).show()
                // 清空输入框
                etInput.setText("")
                // 刷新列表
                loadWords()
            } else {
                Toast.makeText(this, "添加单词失败，请重试", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "处理过程中发生错误：${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * 从输入文本中提取所有英文单词
     * @param text 输入文本
     * @return 提取出的单词列表（去重、转小写）
     */
    private fun extractWords(text: String): List<String> {
        // 使用正则表达式匹配英文单词（字母开头，可包含连字符）
        val regex = Regex("\\b[a-zA-Z]+(?:-[a-zA-Z]+)*\\b")
        val matches = regex.findAll(text)
        
        // 提取单词并转小写去重
        return matches.map { it.value.lowercase() }
            .distinct()
            .filter { it.length > 0 }
            .toList()
    }

    /**
     * 处理更新单词状态
     */
    private fun handleUpdateStatus(word: Word, newStatus: Int) {
        if (!isClickValid()) return

        try {
            val success = dbHelper.updateWordStatus(word.id, newStatus)
            if (success) {
                Toast.makeText(
                    this,
                    "已将\"${word.word}\"标记为：${Word.getStatusText(newStatus)}",
                    Toast.LENGTH_SHORT
                ).show()
                loadWords()
            } else {
                Toast.makeText(this, "更新失败，请重试", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "更新过程中发生错误", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * 处理删除单词
     */
    private fun handleDeleteWord(word: Word) {
        if (!isClickValid()) return

        // 弹出确认对话框
        AlertDialog.Builder(this)
            .setTitle("确认删除")
            .setMessage("确定要删除单词\"${word.word}\"吗？")
            .setPositiveButton("删除") { _, _ ->
                try {
                    val success = dbHelper.deleteWord(word.id)
                    if (success) {
                        Toast.makeText(this, "已删除单词\"${word.word}\"", Toast.LENGTH_SHORT).show()
                        loadWords()
                    } else {
                        Toast.makeText(this, "删除失败，请重试", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this, "删除过程中发生错误", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("取消", null)
            .show()
    }

    /**
     * 处理清空全部单词
     */
    private fun handleClearAll() {
        if (!isClickValid()) return

        // 弹出确认对话框
        AlertDialog.Builder(this)
            .setTitle("确认清空")
            .setMessage("确定要清空所有单词记录吗？此操作不可恢复！")
            .setPositiveButton("清空") { _, _ ->
                try {
                    val success = dbHelper.deleteAllWords()
                    if (success) {
                        Toast.makeText(this, "已清空所有记录", Toast.LENGTH_SHORT).show()
                        loadWords()
                    } else {
                        Toast.makeText(this, "清空失败，请重试", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this, "清空过程中发生错误", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("取消", null)
            .show()
    }

    /**
     * 从数据库加载单词列表并更新UI
     */
    private fun loadWords() {
        try {
            val words = dbHelper.getAllWords()
            wordAdapter.updateWords(words)
            
            // 根据是否有数据显示/隐藏空数据提示
            if (words.isEmpty()) {
                tvEmptyHint.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmptyHint.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "加载单词列表失败", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * 防止按钮重复点击（500毫秒内只响应一次点击）
     */
    private fun isClickValid(): Boolean {
        val currentTime = System.currentTimeMillis()
        return if (currentTime - lastClickTime > 500) {
            lastClickTime = currentTime
            true
        } else {
            false
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // 关闭数据库连接
        dbHelper.close()
    }
}
