package com.example.androidhilt.mode

import com.example.androidhilt.QualifierTestHelper
import com.example.androidhilt.TestData
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton


/*
    自定义 标注
 */

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class HeadDataQualifierTestHelper

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PublicQualifierTestHelper


/**
 * 模拟第三方，使用注入
 */
@Module
@InstallIn(SingletonComponent::class)
object QualifierModule {

    /**
     * 第三方 数据类的实例提供类
     */
    @Provides
    fun provideTestData(): TestData {
        return TestData("第三方数据类")
    }

    /**
     * 第三方类的  注入提供类，带 参数
     */
    @Provides
    @Singleton
    @HeadDataQualifierTestHelper
    fun provideHelperData(testData: TestData): QualifierTestHelper {
        return QualifierTestHelper().apply {
            setHeaderData(testData)
        }
    }

    /**
     * 第三方类的 注入类，无参数
     */
    @Provides
    @Singleton
    @PublicQualifierTestHelper
    fun providePublicData():QualifierTestHelper{
        return QualifierTestHelper()
    }

}