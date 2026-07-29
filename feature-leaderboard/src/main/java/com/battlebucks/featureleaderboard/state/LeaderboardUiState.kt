package com.battlebucks.featureleaderboard.state

import com.battlebucks.model.LeaderboardPlayer

data class LeaderboardUiState(
    val players: List<LeaderboardPlayer> = emptyList()
)