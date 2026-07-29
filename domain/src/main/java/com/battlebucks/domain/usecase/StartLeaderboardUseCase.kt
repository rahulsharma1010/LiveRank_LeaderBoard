package com.battlebucks.domain.usecase

import com.battlebucks.domain.repository.LeaderboardRepository

class StartLeaderboardUseCase(
    private val repository: LeaderboardRepository
) {

    suspend operator fun invoke() {
        repository.start()
    }
}