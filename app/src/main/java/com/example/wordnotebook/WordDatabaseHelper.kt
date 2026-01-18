package com.example.wordnotebook

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * SQLite数据库辅助类，用于管理单词数据的存储
 */
class WordDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "word_notebook.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_WORDS = "words"
        private const val COLUMN_ID = "id"
        private const val COLUMN_WORD = "word"
        private const val COLUMN_STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // 创建单词表
        val createTableSql = """
            CREATE TABLE $TABLE_WORDS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_WORD TEXT UNIQUE NOT NULL,
                $COLUMN_STATUS INTEGER DEFAULT 0
            )
        """.trimIndent()
        db.execSQL(createTableSql)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_WORDS")
        onCreate(db)
    }

    /**
     * 插入或更新单词（如果单词已存在则更新状态）
     * @return 新插入或更新的单词ID，失败返回-1
     */
    fun insertOrUpdateWord(word: String, status: Int = Word.STATUS_NEW): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_WORD, word)
            put(COLUMN_STATUS, status)
        }

        return try {
            // 先尝试插入
            val result = db.insertWithOnConflict(
                TABLE_WORDS,
                null,
                values,
                SQLiteDatabase.CONFLICT_REPLACE
            )
            result
        } catch (e: Exception) {
            e.printStackTrace()
            -1
        }
    }

    /**
     * 批量插入单词
     */
    fun insertWords(words: List<String>): Int {
        var successCount = 0
        val db = writableDatabase
        db.beginTransaction()
        try {
            words.forEach { word ->
                if (insertOrUpdateWord(word) > 0) {
                    successCount++
                }
            }
            db.setTransactionSuccessful()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            db.endTransaction()
        }
        return successCount
    }

    /**
     * 获取所有单词列表
     */
    fun getAllWords(): List<Word> {
        val wordList = mutableListOf<Word>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_WORDS,
            null,
            null,
            null,
            null,
            null,
            "$COLUMN_ID DESC"  // 按ID降序排列，最新的在前
        )

        cursor.use {
            while (it.moveToNext()) {
                val id = it.getLong(it.getColumnIndexOrThrow(COLUMN_ID))
                val word = it.getString(it.getColumnIndexOrThrow(COLUMN_WORD))
                val status = it.getInt(it.getColumnIndexOrThrow(COLUMN_STATUS))
                wordList.add(Word(id, word, status))
            }
        }
        return wordList
    }

    /**
     * 更新单词状态
     */
    fun updateWordStatus(id: Long, status: Int): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_STATUS, status)
        }
        val rowsAffected = db.update(
            TABLE_WORDS,
            values,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
        return rowsAffected > 0
    }

    /**
     * 删除指定单词
     */
    fun deleteWord(id: Long): Boolean {
        val db = writableDatabase
        val rowsAffected = db.delete(
            TABLE_WORDS,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
        return rowsAffected > 0
    }

    /**
     * 清空所有单词
     */
    fun deleteAllWords(): Boolean {
        val db = writableDatabase
        return try {
            db.delete(TABLE_WORDS, null, null)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * 检查单词是否存在
     */
    fun wordExists(word: String): Boolean {
        val db = readableDatabase
        val cursor = db.query(
            TABLE_WORDS,
            arrayOf(COLUMN_ID),
            "$COLUMN_WORD = ?",
            arrayOf(word),
            null,
            null,
            null,
            "1"
        )
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }
}
