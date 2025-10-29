package com.github.contanzin.listas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.contanzin.listas.repository.getAllBoardGames
import com.github.contanzin.listas.repository.getAllGamesPublishers
import com.github.contanzin.listas.repository.getBoardGamesBy
import com.github.contanzin.listas.ui.components.BoardGameCardList
import com.github.contanzin.listas.ui.components.GamePublisherCard
import com.github.contanzin.listas.ui.components.GameSearchBar
import com.github.contanzin.listas.ui.components.BoardGameCardGrid
import com.github.contanzin.listas.ui.theme.ListasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    var gamesPublisherState by remember { mutableStateOf(getAllGamesPublishers()) }
    var boardGamesListState by remember { mutableStateOf(getAllBoardGames()) }
    var isGrid by remember { mutableStateOf(false) }
    var searchTextState by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Título + botão de alternância Lista/Grid
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "BoardGames",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            IconButton(onClick = { isGrid = !isGrid }) {
                if (isGrid) {
                    Icon(
                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = "Mostrar em lista"
                    )
                } else {
                    Icon(
                        imageVector = Icons.Filled.List,
                        contentDescription = "Mostrar em grid"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        GameSearchBar(
            label = "Nome do Jogo",
            searchText = searchTextState,
            onSearchTextChanged = { searchTextState = it },
            onSearch = { query ->
                boardGamesListState = getBoardGamesBy(query)
            },
            onClear = {
                searchTextState = ""
                boardGamesListState = getAllBoardGames()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(gamesPublisherState) { gamePublisher ->
                GamePublisherCard(gamePublisher) {
                    boardGamesListState = getBoardGamesBy(gamePublisher)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (!isGrid) {

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                items(boardGamesListState) { game ->
                    BoardGameCardList(game)
                }
            }
        } else {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(boardGamesListState) { game ->
                    BoardGameCardGrid(boardGame = game)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview(modifier: Modifier = Modifier) {
    ListasTheme {
        GameScreen()
    }
}
