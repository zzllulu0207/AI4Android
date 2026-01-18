package com.example.wordnotebook

import java.io.Serializable

/**
 * 单词数据模型类
 * @param id 单词唯一标识
 * @param word 单词内容
 * @param status 单词状态：0-生词，1-记发音，2-记词义，3-掌握
 */
data class Word(
    val id: Long = 0,
    val word: String,
    var status: Int = 0  // 默认状态为生词
) : Serializable {
    companion object {
        const val STATUS_NEW = 0      // 生词
        const val STATUS_PRONOUNCE = 1 // 记发音
        const val STATUS_MEANING = 2   // 记词义
        const val STATUS_MASTERED = 3  // 掌握

        /**
         * 获取状态对应的中文描述
         */
        fun getStatusText(status: Int): String {
            return when (status) {
                STATUS_NEW -> "生词"
                STATUS_PRONOUNCE -> "记发音"
                STATUS_MEANING -> "记词义"
                STATUS_MASTERED -> "掌握"
                else -> "未知"
            }
        }
    }
}
