package com.example.spacetutorial

import com.example.spacetutorial.cache.IOSDatabaseDriverFactory
import com.example.spacetutorial.model.RocketLaunch
import com.example.spacetutorial.network.SpaceApi
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.context.startKoin
import org.koin.dsl.module

class KoinHelper: KoinComponent {
    private val sdk: SpaceSDK by inject()

    suspend fun getLaunches(forceReload: Boolean): List<RocketLaunch> {
        return sdk.getLaunches(forceReload)
    }
}

fun initKotlin() {
    startKoin {
        modules(module {
            single<SpaceApi> { SpaceApi() }
            single<SpaceSDK> {
                SpaceSDK(
                    databaseDriverFactory = IOSDatabaseDriverFactory(),
                    api = get()
                )
            }
        })
    }
}