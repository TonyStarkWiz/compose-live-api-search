package com.example.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flatMapMerge
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class Meteorite(
    val id: Int,
    val name: String,
    val isFar: Boolean
)

class MainViewmodel : ViewModel() {

    private val _memteorites =
        MutableStateFlow<List<Meteorite>>(emptyList())

    val meteorites: StateFlow<List<Meteorite>> = _memteorites

//    var meteorites2 = MutableStateFlow<List<Meteorite>>(emptyList())
//        private set

    val filteredMeteorites = meteorites.map {
        it.map { m -> m.name }
    }
        .distinctUntilChanged()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val _queryState = MutableStateFlow<String>("")
    val query = _queryState.asStateFlow()


    val queiredMeteorites = query
        .filter {
            it.length > 3
        }
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { q ->
            meteorites.map { l ->
                l.filter { m ->
                    m.name.contains(q)
                }
            }
        }

    val map = mutableMapOf<String, List<String>>(
        "Anthony" to listOf("x", "y", "z"),
        "Andrew" to listOf("a", "b", "c"),
        "David" to listOf("d", "e", "f")
    )

    val tMap = map.flatMap { it.value }

}