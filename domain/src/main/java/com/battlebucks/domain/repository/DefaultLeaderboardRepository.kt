package com.battlebucks.domain.repository

import com.battlebucks.leaderboardengine.LeaderboardEngine
import com.battlebucks.model.LeaderboardState
import com.battlebucks.scoreengine.ScoreEngine
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DefaultLeaderboardRepository(
    private val scoreEngine: ScoreEngine,
    private val leaderboardEngine: LeaderboardEngine
) : LeaderboardRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override val leaderboard: StateFlow<LeaderboardState>
        get() = leaderboardEngine.leaderboard

    override suspend fun start() {

        scope.launch {
            scoreEngine.scoreUpdates.collect { update ->
                leaderboardEngine.process(update)
            }
        }

        scoreEngine.start()
    }

    override fun stop() {
        scoreEngine.stop()
    }
}