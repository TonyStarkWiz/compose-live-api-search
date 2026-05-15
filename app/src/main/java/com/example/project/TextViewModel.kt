package com.example.project

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import java.util.concurrent.ExecutionException
import kotlin.jvm.java

data class SearchUiState(
    val text: Int = 0,
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val image: String = "http://example.com"
)

interface  ProductApi {
    @GET("products")
    suspend fun getSearchUiState(): List<SearchUiState>

}

object RetrofitInstance{
    val api: ProductApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://fakestoreapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductApi::class.java)
    }
}

class TextViewModel : ViewModel() {
    var state by mutableStateOf(SearchUiState())
        private set

    private val _products =
        MutableStateFlow<List<SearchUiState>>(emptyList())

    val products = _products

    val query = MutableStateFlow("")

    val searchProducts = query.flatMapLatest { text ->
        products.map { list ->
            if (text.isBlank()) {
                list
            } else {
                list.filter { product ->
                    product.title.contains(text, ignoreCase = true) ||
                            product.category.contains(text, ignoreCase = true) ||
                            product.description.contains(text, ignoreCase = true)
                }
            }
        }
    }

//    fun updateText(newText: String) {
//        state = state.copy(text = newText)
//    }
//
//    fun textInput() {
//        viewModelScope.launch {
//            state = state.copy(isLoading = true, message = "")
//            delay(2000)
//
//            state = if (state.text.isNotBlank()) {
//                state.copy(isLoading = false, message = "Successful")
//            } else {
//                state.copy(isLoading = false, message = "Empty input")
//            }
//        }
//    }

    fun fetch(){

        viewModelScope.launch {
            try{
                _products.value = RetrofitInstance.api.getSearchUiState()
            }
            catch (e: Exception){
                // TODO
            }
        }
    }

    fun updateText(it: Any) {}
}
