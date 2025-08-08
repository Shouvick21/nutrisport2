package com.nutriSport2.ui.utils

import kotlinx.cinterop.CValue
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreGraphics.CGRect
import platform.CoreGraphics.CGRectGetWidth
import platform.UIKit.UIScreen

@OptIn(ExperimentalForeignApi::class)
actual fun getScreenWidth(): Float {
    val bound: CValue<CGRect> = UIScreen.mainScreen.bounds
    return CGRectGetWidth(bound).toFloat()
}