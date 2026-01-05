package com.example.mylibrary

import android.content.Context

interface MySdkApi {
    fun doSomething(): String
}

internal class MySdkImpl : MySdkApi {
    override fun doSomething(): String {
        return "Hello from MySDK"
    }
}

object MySdk {
    fun init(context: Context): MySdkApi {
        return MySdkImpl()
    }
}
