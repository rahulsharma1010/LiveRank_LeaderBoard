package com.battlebucks.featureleaderboard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.battlebucks.model.LeaderboardPlayer

@Composable
fun LeaderboardList(
    players: List<LeaderboardPlayer>,
    modifier: Modifier = Modifier
) {

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 12.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(
            items = players,
            key = { it.id }
        ) { player ->

            LeaderboardRow(
                player = player

                // We'll add these later
                // rankChanged = ...
                // scoreChanged = ...
            )
        }
    }
}