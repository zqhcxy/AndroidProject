package com.example.androidhilt

import android.R.attr.data
import android.util.Log


/**
 * 模拟第三方数据类
 */
data class TestData(val data: String)

/**
 * 模拟第三方 工具类
 */
class QualifierTestHelper() {

    var mData: TestData= TestData("empty Data")

    fun setHeaderData(data: TestData){
        mData = data

    }


    fun printData(){
        Log.d("QualifierTestHelper","setHeaderData: <${mData.data}>")
    }

}