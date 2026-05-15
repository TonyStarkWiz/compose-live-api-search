package com.example.project

sealed class AppAction{
    data class TextChanged(val text: String):
            AppAction()
        object submit: AppAction()
        object Clear: AppAction()
}