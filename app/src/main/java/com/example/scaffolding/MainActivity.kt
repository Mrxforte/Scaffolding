package com.example.scaffolding

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.scaffolding.ui.theme.ScaffoldingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScaffoldingTheme {
                MainUi()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MainUi() {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = "MyApp") }
                )
            },
            modifier = Modifier.fillMaxSize(),
        ) { innerPadding ->
            Text(
                text = "Hello Scaffold",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
    
    