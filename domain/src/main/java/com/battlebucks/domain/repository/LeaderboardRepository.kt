package com.battlebucks.domain.repository

import com.battlebucks.model.LeaderboardState
import kotlinx.coroutines.flow.StateFlow

interface LeaderboardRepository {

    val leaderboard: StateFlow<LeaderboardState>

    suspend fun start()

    fun stop()
}