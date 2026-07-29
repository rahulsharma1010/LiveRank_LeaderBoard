package com.battlebucks.domain.usecase

import com.battlebucks.domain.repository.LeaderboardRepository
import com.battlebucks.model.LeaderboardState
import kotlinx.coroutines.flow.StateFlow

class ObserveLeaderboardUseCase(
    private val repository: LeaderboardRepository
) {

    operator fun invoke(): StateFlow<LeaderboardState> {
        return repository.leaderboard
    }
}