package com.vk.screenlock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import com.vk.screenlock.navHost.AppNavHost
import com.vk.screenlock.ui.theme.ScreenLockBioMetricApiTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScreenLockBioMetricApiTheme {
                AppNavHost()
            }
        }
    }
}