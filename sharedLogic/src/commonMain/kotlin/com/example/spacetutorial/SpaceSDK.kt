package com.example.spacetutorial

import com.example.spacetutorial.cache.Database
import com.example.spacetutorial.cache.DatabaseDriverFactory
import com.example.spacetutorial.model.RocketLaunch
import com.example.spacetutorial.network.SpaceApi

class SpaceSDK(
    databaseDriverFactory: DatabaseDriverFactory,
    val api: SpaceApi
) {
    private val database = Database(databaseDriverFactory)

    /**
     * 打ち上げ情報を取得する
     *
     * @param forceReload 強制リフレッシュをするかどうか
     *
     * @return 打ち上げ情報のリスト
     */
    @Throws(Exception::class)
    suspend fun getLaunches(forceReload: Boolean): List<RocketLaunch> {
        val cachedLaunches = database.getAllLaunches()
        return if (cachedLaunches.isNotEmpty() && !forceReload) {
            cachedLaunches
        } else {
            api.getAllLaunches().also {
                database.clearAndCreateLaunches(it)
            }
        }
    }
}