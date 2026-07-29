package com.battlebucks.leaderboardengine

import com.battlebucks.model.LeaderboardState
import com.battlebucks.model.Player
import com.battlebucks.model.ScoreUpdate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DefaultLeaderboardEngine(
    private val players: List<Player>
) : LeaderboardEngine {

    private val calculator = RankingCalculator()

    private val scores = mutableMapOf<Int, Int>()

    private val _leaderboard =
        MutableStateFlow(LeaderboardState())

    override val leaderboard: StateFlow<LeaderboardState> =
        _leaderboard.asStateFlow()

    init {
        players.forEach {
            scores[it.id] = 0
        }

        publish()
    }

    override suspend fun process(update: ScoreUpdate) {

        scores[update.playerId] = update.score

        publish()
    }

    override fun reset() {

        scores.keys.forEach {
            scores[it] = 0
        }

        publish()
    }

    private fun publish() {

        _leaderboard.value =
            LeaderboardState(
                players = calculator.calculate(
                    players,
                    scores
                )
            )
    }
}