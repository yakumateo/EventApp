package pe.edu.upc.eventapp.features.home.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import pe.edu.upc.eventapp.features.home.domain.model.Event

@Composable
fun EventDetail(event: Event, onToggleFavorite: () -> Unit) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            AsyncImage(
                model = event.image,
                contentDescription = event.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentScale = ContentScale.FillWidth
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = event.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (event.isFavorite)
                            Icons.Default.Favorite
                        else
                            Icons.Default.FavoriteBorder,
                        contentDescription = "Toggle favorite"
                    )
                }
                Text(text = "📍 ${event.location}", modifier = Modifier.padding(top = 8.dp))
                Text(text = "📅 ${event.date}", modifier = Modifier.padding(top = 4.dp))
                Text(text = "🎭 ${event.type}", modifier = Modifier.padding(top = 4.dp))
                Text(text = "🏷️ ${event.category}", modifier = Modifier.padding(top = 4.dp))
                Text(text = "🌐 ${event.website}", modifier = Modifier.padding(top = 4.dp))
                Text(text = "⭐ ${event.rating}", modifier = Modifier.padding(top = 4.dp))
                Text(
                    text = event.description,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}