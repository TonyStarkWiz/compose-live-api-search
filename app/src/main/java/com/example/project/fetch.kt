package com.example.project

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

//fun fetch(){
//
//val client = HttpClient(CIO)
//
//viewModelScope.launch(Dispatchers.IO){
//    val data = api.getData("https://fakestoreapi.com/products")
//    withContext(Dispatchers.Main) {
//        println(data)
//    }
//}
//val response: HttpResponse = client.get("https://fakestoreapi.com/products")
//
//
//val responseBody = response.bodyAsText()
//
//println(responseBody)
//
//client.close()
//}