package com.battlebucks.liverank.di

import com.battlebucks.domain.repository.DefaultLeaderboardRepository
import com.battlebucks.domain.repository.LeaderboardRepository
import com.battlebucks.domain.usecase.ObserveLeaderboardUseCase
import com.battlebucks.domain.usecase.StartLeaderboardUseCase
import com.battlebucks.leaderboardengine.DefaultLeaderboardEngine
import com.battlebucks.leaderboardengine.LeaderboardEngine
import com.battlebucks.scoreengine.DefaultScoreEngine
import com.battlebucks.scoreengine.ScoreEngine
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object EngineModule {

    @Provides
    @Singleton
    fun provideScoreEngine(): ScoreEngine =
        DefaultScoreEngine()

    @Provides
    @Singleton
    fun provideLeaderboardEngine(
        scoreEngine: ScoreEngine
    ): LeaderboardEngine =
        DefaultLeaderboardEngine(scoreEngine.players)

    @Provides
    @Singleton
    fun provideLeaderboardRepository(
        scoreEngine: ScoreEngine,
        leaderboardEngine: LeaderboardEngine
    ): LeaderboardRepository =
        DefaultLeaderboardRepository(
            scoreEngine,
            leaderboardEngine
        )

    @Provides
    fun provideObserveLeaderboardUseCase(
        repository: LeaderboardRepository
    ) = ObserveLeaderboardUseCase(repository)

    @Provides
    fun provideStartLeaderboardUseCase(
        repository: LeaderboardRepository
    ) = StartLeaderboardUseCase(repository)
}