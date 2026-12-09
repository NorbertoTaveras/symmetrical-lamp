package com.norbertotaveras.rm_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.norbertotaveras.rm_android.presentation.navigation.RickAndMortyNavHost
import com.norbertotaveras.rm_android.presentation.ui.theme.RmandroidTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RmandroidTheme {
                RickAndMortyNavHost()
            }
        }
    }
}
