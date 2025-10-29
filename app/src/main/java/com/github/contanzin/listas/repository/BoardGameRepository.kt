package com.github.contanzin.listas.repository

import com.github.contanzin.listas.R
import com.github.contanzin.listas.model.BoardGame
import com.github.contanzin.listas.model.GamePublisher

fun getAllBoardGames(): List<BoardGame> {
    return listOf(
        BoardGame("Azul", listOf(Asmodee), imageRes = R.drawable.logo),
        BoardGame("Ticket To Ride", listOf(Asmodee), imageRes = R.drawable.logo),
    )
}

fun getBoardGamesBy(gamePublisher:
                    GamePublisher
): List<BoardGame> {
    return getAllBoardGames().filter {

        it.gamePublisher.contains(gamePublisher)
    }
}

fun getBoardGamesBy(title: String):
        List<BoardGame> {
    return getAllBoardGames().filter {
        it.title.startsWith(prefix =
            title, ignoreCase = true)
    }
}