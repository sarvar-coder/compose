@file:OptIn(ExperimentalMaterial3Api::class)

package com.bss.findtime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.res.stringResource
import com.bss.findtime.MainView
import io.github.aakira.napier.Napier
import io.github.aakira.napier.DebugAntilog

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        Napier.base(DebugAntilog())
        setContent {
            MainView {
                TopAppBar(
                    {
                        when (it) {
                            0 -> Text(text =  "World Clocks")
                            else -> Text(text = "Find Meeting")
                        }
                    }, colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}

@Composable
fun HelloScreen() {
    Text("Hello KMP!")
}