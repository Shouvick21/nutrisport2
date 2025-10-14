package com.example.nutrisport2

enum class PlatformName{
    ANDROID,
    IOS
}


expect fun getPlatform(): String