package com.nutriSport2.ui.utils

import android.content.res.Resources

actual fun getScreenWidth(): Float {
    return Resources.getSystem().displayMetrics.widthPixels /
            Resources.getSystem().displayMetrics.density
}