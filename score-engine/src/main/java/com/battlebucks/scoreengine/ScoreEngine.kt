package com.battlebucks.scoreengine

import com.battlebucks.model.Player
import com.battlebucks.model.ScoreUpdate
import kotlinx.coroutines.flow.Flow

interface ScoreEngine {

    val players: List<Player>

    val scoreUpdates: Flow<ScoreUpdate>

    suspend fun start()

    fun stop()
}