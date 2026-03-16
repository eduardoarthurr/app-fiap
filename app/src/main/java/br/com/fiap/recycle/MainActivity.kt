package br.com.fiap.recycle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.fiap.recycle.navigation.NavigationRoutes
import br.com.fiap.recycle.ui.theme.RecycleMapTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecycleMapTheme {
                NavigationRoutes()
            }
        }
    }
}
