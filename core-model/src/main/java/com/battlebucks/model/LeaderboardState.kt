package com.battlebucks.model

data class LeaderboardState(
    val players: List<LeaderboardPlayer> = emptyList()
)