package com.example.sampleapp.shared

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

actual fun platformName(): String = "iPhone"

fun MainViewController(): UIViewController = ComposeUIViewController {
    SampleApp()
}
