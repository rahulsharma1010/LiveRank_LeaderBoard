package com.battlebucks.leaderboardengine

import com.battlebucks.model.LeaderboardState
import com.battlebucks.model.ScoreUpdate
import kotlinx.coroutines.flow.StateFlow

interface LeaderboardEngine {

    val leaderboard: StateFlow<LeaderboardState>

    suspend fun process(update: ScoreUpdate)

    fun reset()
}