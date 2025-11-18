package com.example.androidhilt

import jakarta.inject.Inject


/**
 * 构造函数 注入，最常见的注入方式
 * 在类的构造函数上添加 @Inject 注解，Hilt 就会知道如何创建这个类的实例
 */
class MyRepository @Inject constructor() {

    fun getData(): String {
        return "Hello, Hilt! use constructor"
    }

}