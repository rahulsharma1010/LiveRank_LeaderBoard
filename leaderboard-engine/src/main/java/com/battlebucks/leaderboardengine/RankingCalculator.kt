package com.battlebucks.leaderboardengine

import com.battlebucks.model.LeaderboardPlayer
import com.battlebucks.model.Player

open class RankingCalculator {

    fun calculate(
        players: List<Player>,
        scores: Map<Int, Int>
    ): List<LeaderboardPlayer> {

        val sorted = players
            .map {
                LeaderboardPlayer(
                    id = it.id,
                    name = it.name,
                    score = scores[it.id] ?: 0,
                    rank = 0
                )
            }
            .sortedByDescending { it.score }

        val ranked = mutableListOf<LeaderboardPlayer>()

        var currentRank = 1
        var previousScore: Int? = null

        sorted.forEachIndexed { index, player ->

            if (previousScore != player.score) {
                currentRank = index + 1
            }

            ranked += player.copy(rank = currentRank)

            previousScore = player.score
        }

        return ranked
    }
}