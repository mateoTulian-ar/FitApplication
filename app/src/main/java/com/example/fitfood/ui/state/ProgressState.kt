package com.example.fitfood.ui.state

sealed class ProgressState {
    data object IsLoading: ProgressState()
    data object None: ProgressState()
}