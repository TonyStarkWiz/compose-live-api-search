package com.example.project

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

import coil3.compose.AsyncImage


//viewModel
//   producers.Mutables<>()
//    query = Mutables<>
//
//SearchProducts = query.filter {}
//                      .distintUnitChanged()
//                      .debounce
//                      .flatMap


//class SearchViewModel : ViewModel() {
//
//    var state by mutableStateOf(SearchUiState())
//        private set
//
//    fun updateText(newText: String) {
//        state = state.copy(text = newText)
//
//        performApiSearch(newText)
//    }
//
//    private fun performApiSearch(query: String) {
//        if (query.isBlank()) {
//            state = state.copy(isLoading = false, message = "Type something")
//            return
//        }
//
//        state = state.copy(isLoading = true, message = "Searching for: $query...")
//
//
//        state = state.copy(isLoading = false, message = "Results for: $query")
//    }
//}

// 3. UI Component
@Composable
fun SearchScreen(viewModel: TextViewModel) {
    val results by viewModel.searchProducts.collectAsState(
        initial = emptyList()
    )

    val qt = viewModel.query.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetch()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        TextField(
            value = qt.value,
            onValueChange = { viewModel.query.value = it },
            label = { Text("Label") }
        )


        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(results) { result ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        AsyncImage(
                            model = result.image,
                            contentDescription = result.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = result.title)

                        Text(text = result.category)
                    }
                }
            }
        }
    }
}
