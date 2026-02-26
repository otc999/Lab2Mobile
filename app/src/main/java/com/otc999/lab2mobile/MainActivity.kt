package com.otc999.lab2mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.otc999.lab2mobile.ui.components.GalleryScreen
import com.otc999.lab2mobile.ui.theme.Lab2MobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            Lab2MobileTheme(dynamicColor = false) {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                ) {
                    GalleryScreen()
                }
            }
        }
    }
}