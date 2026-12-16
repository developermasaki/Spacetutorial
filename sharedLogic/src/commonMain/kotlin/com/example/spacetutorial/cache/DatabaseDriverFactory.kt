package com.example.spacetutorial.cache

import app.cash.sqldelight.db.SqlDriver

/**
 * SQLiteドライバーを生成するためのインターフェース
 */
interface DatabaseDriverFactory {
    /**
     * SQLiteドライバーを返す
     *
     * @return SQLiteドライバー
     */
    fun createDriver(): SqlDriver
}