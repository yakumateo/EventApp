package pe.edu.upc.eventapp.features.home.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun FavoriteList(
    state: HomeState,
    onDelete: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        when {
            state.favoriteEvents.isNotEmpty() -> {
                LazyColumn {
                    items(state.favoriteEvents) { event ->
                        FavoriteItem(event = event) {
                            onDelete(event.id)
                        }
                    }
                }
            }
            else -> {
                Text(
                    text = "No favorites yet",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}