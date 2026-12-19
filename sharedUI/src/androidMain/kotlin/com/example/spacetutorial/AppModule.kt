package com.example.spacetutorial

import com.example.spacetutorial.cache.AndroidDatabaseDriverFactory
import com.example.spacetutorial.network.SpaceApi
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single<SpaceApi> { SpaceApi() }
    single<SpaceSDK> {
        SpaceSDK(
            databaseDriverFactory = AndroidDatabaseDriverFactory(androidContext()),
            api = get()
        )
    }
}