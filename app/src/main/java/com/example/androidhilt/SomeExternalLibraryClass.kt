package com.example.androidhilt

import android.util.Log

/**
 * 用于测试的 外部 单独类
 */
class SomeExternalLibraryClass {



    fun getSomeExternalData(){
        Log.d("SomeExternalLibraryClass","Hilt no constructor，use @Provides")
    }
}