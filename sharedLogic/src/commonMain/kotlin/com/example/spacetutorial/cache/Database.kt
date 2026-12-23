package com.example.spacetutorial.cache

import com.example.spacetutorial.model.Image
import com.example.spacetutorial.model.LaunchStatus
import com.example.spacetutorial.model.RocketLaunch

/**
 * データベースを操作するためのクラス
 */
internal class Database(
    databaseDriverFactory: DatabaseDriverFactory
) {
    private val database = AppDatabase(databaseDriverFactory.createDriver())
    private val dbQuery = database.appDatabaseQueries

    /**
     * 全ての打ち上げ情報を取得する
     */
    internal fun getAllLaunches(): List<RocketLaunch> {
        return dbQuery.selectAllLaunchesInfo(::mapLaunchSelecting).executeAsList()
    }

    /**
     * 保存した打ち上げ情報をマッピングする
     *
     * @return 打ち上げ情報
     */
    private fun mapLaunchSelecting(
        flightNumber: String,
        missionName: String,
        launchDateUTC: String,
        imageSmall: String,
        imageLarge: String,
        statusId: Long,
        statusName: String,
        statusDescription: String
    ): RocketLaunch {
        return RocketLaunch(
            id = flightNumber,
            missionName = missionName,
            launchDateUTC = launchDateUTC,
            image = Image(
                small = imageSmall,
                large = imageLarge
            ),
            status = LaunchStatus(
                id = statusId.toInt(),
                name = statusName,
                description = statusDescription
            )
        )
    }

    /**
     * 保存した打ち上げ情報を削除して新しい打ち上げ情報を保存する
     */
    internal fun clearAndCreateLaunches(launches: List<RocketLaunch>) {
        dbQuery.transaction {
            dbQuery.removeAllLaunches()
            launches.forEach { launch ->
                dbQuery.insertLaunch(
                    flightNumber = launch.id,
                    missionName = launch.missionName,
                    launchDateUTC = launch.launchDateUTC,
                    imageSmall = launch.image.small,
                    imageLarge = launch.image.large,
                    statusId = launch.status.id.toLong(),
                    statusName = launch.status.name,
                    statusDescription = launch.status.description
                )
            }
        }
    }
}