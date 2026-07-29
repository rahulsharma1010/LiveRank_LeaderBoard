package com.battlebucks.scoreengine

import com.battlebucks.model.Player
import com.battlebucks.model.ScoreUpdate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.random.Random

class DefaultScoreEngine : ScoreEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val random = Random(100)

    private val scores = mutableMapOf<Int, Int>()

    override val players: List<Player> =
        List(10) {
            Player(
                id = it + 1,
                name = "Player ${it + 1}"
            )
        }

    private val _scoreUpdates = MutableSharedFlow<ScoreUpdate>(
        replay = 0,
        extraBufferCapacity = 64
    )

    override val scoreUpdates: Flow<ScoreUpdate> =
        _scoreUpdates.asSharedFlow()

    private var job: Job? = null

    init {
        players.forEach {
            scores[it.id] = 0
        }
    }

    override suspend fun start() {

        if (job != null)
            return

        job = scope.launch {

            while (isActive) {

                delay(random.nextLong(500, 2001))

                val player =
                    players.random(random)

                val increase =
                    random.nextInt(1, 101)

                val newScore =
                    scores.getValue(player.id) + increase

                scores[player.id] = newScore

                _scoreUpdates.emit(
                    ScoreUpdate(
                        playerId = player.id,
                        score = newScore
                    )
                )
            }
        }
    }

    override fun stop() {
        job?.cancel()
        job = null
    }
}