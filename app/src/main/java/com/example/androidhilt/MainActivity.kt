package com.example.androidhilt

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidhilt.mode.AnalyticsService
import com.example.androidhilt.mode.HasHeadTestHelper
import com.example.androidhilt.mode.PublicTestHelper
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


/**
 *  activity 使用 @AndroidEntryPoint，告诉 Hilt 这个类需要 注入依赖
 *  「注意」如果在fragment里使用，那么承载的Activity也要实现
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    companion object{
        private const val TAG = "MainActivity"
    }

    /*
        直接在字段上使用 @Inject 来获取实例,Hilt 会话onCreate 创建实例并赋值
     */

    @Inject
    lateinit var myRepository: MyRepository

    @Inject
    lateinit var someExternalLibraryClass: SomeExternalLibraryClass

    @Inject
    lateinit var analyticsService: AnalyticsService

    @Inject
    lateinit var hasHeadTestHelper: HasHeadTestHelper

    @Inject
    lateinit var publicTestHelper: PublicTestHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        //使用 构造函数注入
        val myRepositoryData = myRepository.getData()
        Log.d(TAG,"Hilt myRepository data: $myRepositoryData")

        //使用@Module和@Provides，非构造函数注入
        someExternalLibraryClass.getSomeExternalData()

        //使用@Module和@Binds 方式 注入，实现接口
        analyticsService.trackEvent("Hilt Interface")



        //第三方使用 注入，且同函数不同类型调用

        //自带额外参数，比如okhttp 自带带头账号验证
        hasHeadTestHelper.show()
        //通用无不带额外参数
        publicTestHelper.show()

    }
}