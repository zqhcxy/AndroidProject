package com.example.androidhilt.mode

import com.example.androidhilt.SomeExternalLibraryClass
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


/**
 * 创建一个 Hilt 模块来告诉 Hilt 如何提供这些类型的实例
 * 用于无法使用 构造函数注入的 注入
 * @InstallIn（...） 表示绑定在哪个组件上
 *      SingletonComponent::class：全局单例，随 Application 存在。
 *      ViewModelComponent::class：随 ViewModel 存在。
 *      ActivityComponent::class：随 Activity 存在。
 */
@Module //构建一个Hilt模块
@InstallIn(SingletonComponent::class)// SingletonComponent 表示这个绑定的生命周期与应用相同。就是当前module绑定在哪个组件上
object AppModule {

    @Provides
    @Singleton // @Singleton 确保全局只有一个实例
    fun provideExternalLibraryClass(): SomeExternalLibraryClass{
        return SomeExternalLibraryClass()
    }

}