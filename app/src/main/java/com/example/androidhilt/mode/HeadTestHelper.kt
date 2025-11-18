package com.example.androidhilt.mode

import com.example.androidhilt.QualifierTestHelper
import javax.inject.Inject


/**
 * 使用 第三方，注入的类，使用 注入方式
 */
class HasHeadTestHelper @Inject constructor(@HeadDataQualifierTestHelper private val qualifierTestHelper: QualifierTestHelper) {

    fun show(){
        qualifierTestHelper.printData()
    }
}

class PublicTestHelper @Inject constructor(@PublicQualifierTestHelper private val qualifierTestHelper: QualifierTestHelper) {
    fun show(){
        qualifierTestHelper.printData()
    }
}