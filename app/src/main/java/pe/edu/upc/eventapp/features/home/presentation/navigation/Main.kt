package pe.edu.upc.eventapp.features.home.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.upc.eventapp.features.home.presentation.FavoriteList
import pe.edu.upc.eventapp.features.home.presentation.HomeViewModel
import androidx.compose.runtime.collectAsState

@Composable
fun Main() {
    val viewModel: HomeViewModel = viewModel()
    val state = viewModel.state.collectAsState().value

    var selectedTab by rememberSaveable { mutableStateOf(MainTab.Events) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                MainTab.entries.forEach { tab ->
                    val selected = selectedTab == tab
                    NavigationBarItem(
                        selected = selected,
                        onClick = { selectedTab = tab },
                        label = { Text(text = tab.label) },
                        icon = {}
                    )
                }
            }
        }
    ) { paddingValues ->
        when (selectedTab) {
            MainTab.Events -> HomeNavHost(
                viewModel = viewModel,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
            MainTab.Favorites -> FavoriteList(
                state = state,
                onDelete = { viewModel.toggleFavorite(it) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}