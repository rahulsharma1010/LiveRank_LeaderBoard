package com.battlebucks.leaderboardengine

import com.battlebucks.model.Player
import com.battlebucks.model.ScoreUpdate
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class DefaultLeaderboardEngineTest {

    private lateinit var engine: DefaultLeaderboardEngine

    @Before
    fun setup() {
        engine = DefaultLeaderboardEngine(
            listOf(
                Player(1, "Rahul"),
                Player(2, "Aman"),
                Player(3, "John")
            )
        )
    }

    @Test
    fun `initial leaderboard contains all players`() {

        val leaderboard = engine.leaderboard.value

        assertEquals(3, leaderboard.players.size)
    }

    @Test
    fun `all scores are zero initially`() {

        val leaderboard = engine.leaderboard.value

        assertTrue(
            leaderboard.players.all { it.score == 0 }
        )
    }

    @Test
    fun `score update changes player score`() = runTest {

        engine.process(
            ScoreUpdate(
                playerId = 1,
                score = 120
            )
        )

        val player = engine.leaderboard.value.players.first {
            it.id == 1
        }

        assertEquals(120, player.score)
    }

    @Test
    fun `highest score gets rank one`() = runTest {

        engine.process(ScoreUpdate(1, 100))
        engine.process(ScoreUpdate(2, 250))
        engine.process(ScoreUpdate(3, 180))

        val leaderboard = engine.leaderboard.value.players

        assertEquals(2, leaderboard[0].id)
        assertEquals(250, leaderboard[0].score)
        assertEquals(1, leaderboard[0].rank)
    }

    @Test
    fun `reset clears all scores`() = runTest {

        engine.process(ScoreUpdate(1, 500))
        engine.process(ScoreUpdate(2, 300))

        engine.reset()

        val leaderboard = engine.leaderboard.value

        assertTrue(
            leaderboard.players.all { it.score == 0 }
        )
    }
}