package com.github.contanzin.listas.model

data class BoardGame(
    val title: String,
    val gamePublisher: List<GamePublisher>,
    val imageRes: Int
)
