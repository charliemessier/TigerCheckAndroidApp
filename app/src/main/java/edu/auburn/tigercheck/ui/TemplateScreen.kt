package edu.auburn.tigercheck.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemplateScreen(
    templateId: Int,
    vm: TemplateViewModel = viewModel()
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(templateId) {
        vm.loadTemplate(templateId)
    }

    when (state) {
        is TemplateUiState.Loading -> Box(Modifier.fillMaxSize()) { CircularProgressIndicator() }
        is TemplateUiState.Error -> Text("Error: ${(state as TemplateUiState.Error).message}")
        is TemplateUiState.Loaded -> {
            val tmpl = (state as TemplateUiState.Loaded).template
            Scaffold(
                topBar = { TopAppBar(title = { Text(tmpl.name) }) }
            ) { inner ->
                LazyColumn(
                    contentPadding = inner,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Text(
                            "Stations (${tmpl.stations.size})",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    items(tmpl.stations) { station ->
                        Card {
                            Column(
                                Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(station.name, style = MaterialTheme.typography.titleMedium)
                                station.fields.forEach { f ->
                                    Text("- ${f.fieldType}: ${f.text}")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
