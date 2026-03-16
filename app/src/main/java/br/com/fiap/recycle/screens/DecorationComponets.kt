package br.com.fiap.recycle.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.recycle.ui.theme.RecycleMapTheme

@Composable
fun TopCard(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(330.dp)
    ) {

        Canvas(
            modifier = Modifier
                .fillMaxSize()
        ) {

            val path = Path().apply {
                moveTo(0f, 0f)                  // topo esquerdo
                lineTo(size.width, 0f)          // topo direito
                lineTo(size.width, size.height * 1f)
                lineTo(0f, size.height * 0.55f) // cria a diagonal
                close()
            }

            drawPath(
                path = path,
                color = Color(0xFF1F8AA5)
            )
        }
    }
}

@Preview
@Composable
private fun TopCardPreview() {
    RecycleMapTheme {
        TopCard()
    }
}


@Composable
fun TitleComponent(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 50.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "RecycleMap",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Preview
@Composable
private fun TitleComponentPrevie() {
    RecycleMapTheme {
        TitleComponent()
    }
}
