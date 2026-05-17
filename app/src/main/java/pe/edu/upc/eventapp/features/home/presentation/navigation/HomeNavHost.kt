package pe.edu.upc.eventapp.features.home.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import pe.edu.upc.eventapp.features.home.presentation.EventDetail
import pe.edu.upc.eventapp.features.home.presentation.EventList
import pe.edu.upc.eventapp.features.home.presentation.HomeViewModel

@Composable
fun HomeNavHost(viewModel: HomeViewModel, modifier: Modifier = Modifier) {
    val state = viewModel.state.collectAsState().value
    val navController = rememberNavController()
    val selectedEventId = remember { mutableStateOf<Int?>(null) }

    NavHost(
        navController = navController,
        startDestination = "event_list",
        modifier = modifier
    ) {
        composable("event_list") {
            EventList(
                state = state,
                onEventClick = { event ->
                    selectedEventId.value = event.id
                    navController.navigate("event_detail")
                },
                onClearError = { viewModel.clearError() }
            )
        }

        composable("event_detail") {
            // busca el evento actualizado desde el estado cada vez que recompone
            val event = state.events.find { it.id == selectedEventId.value }
            event?.let {
                EventDetail(
                    event = it,
                    onToggleFavorite = {
                        viewModel.toggleFavorite(it.id)
                    }
                )
            }
        }
    }
}