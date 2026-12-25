
package com.aistudio.aivideocreator.vdxqtr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import com.aistudio.aivideocreator.vdxqtr.ui.navigation.PixoNavHost
import com.aistudio.aivideocreator.vdxqtr.ui.theme.PixoGITheme
import com.aistudio.aivideocreator.vdxqtr.ui.theme.PixoNight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(PixoNight.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(PixoNight.toArgb()),
        )
        setContent {
            PixoGITheme {
                PixoNavHost()
            }
        }
    }
}
