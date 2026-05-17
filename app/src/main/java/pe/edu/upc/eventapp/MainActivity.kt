package pe.edu.upc.eventapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import pe.edu.upc.eventapp.ui.theme.EventAppTheme
import pe.edu.upc.eventapp.features.home.presentation.navigation.Main
import pe.edu.upc.eventapp.ui.theme.EventAppTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EventAppTheme {
                Main()
            }
        }
    }
}