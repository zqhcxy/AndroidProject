package com.example.androidhilt.mode

import android.util.Log
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import javax.inject.Inject


/**
 * 定义一个接口
 */
interface AnalyticsService {
    fun trackEvent(eventName: String)
}

/**
 * 实现一个 接口实现类，使用 构造函数注入方式
 */
class AnalyticsServiceImpl @Inject constructor():AnalyticsService{
    override fun trackEvent(eventName: String) {
        Log.d("","Hilt interface , AnalyticsServiceImpl trackEvent: $eventName")
    }

}


/**
 * 使用 接口的 注入， 使用@Bind
 */
@Module
@InstallIn(ActivityComponent::class)
abstract class AnalyticsModule {

    @Binds
    abstract fun bindAnalyticsService(analyticsServiceImpl: AnalyticsServiceImpl):AnalyticsService

}