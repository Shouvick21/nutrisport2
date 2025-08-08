package com.example.nutrisport2

import androidx.compose.ui.window.ComposeUIViewController
import com.di.app.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }