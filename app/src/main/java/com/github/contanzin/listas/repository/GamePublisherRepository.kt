package com.github.contanzin.listas.repository

import com.github.contanzin.listas.model.GamePublisher

val Asmodee = GamePublisher("Asmodee")
val Devir = GamePublisher("Devir")
val PaperGames = GamePublisher("PaperGames")
fun getAllGamesPublishers():
        List<GamePublisher> {
    return listOf(
        Asmodee,
        Devir,
        PaperGames
    )
}