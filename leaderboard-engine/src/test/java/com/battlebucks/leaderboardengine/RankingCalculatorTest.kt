package com.battlebucks.leaderboardengine

import com.battlebucks.model.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RankingCalculatorTest {

    private lateinit var calculator: RankingCalculator

    @Before
    fun setup() {
        calculator = RankingCalculator()
    }

    @Test
    fun `empty player list returns empty leaderboard`() {

        val result = calculator.calculate(
            players = emptyList(),
            scores = emptyMap()
        )

        assertTrue(result.isEmpty())
    }

    @Test
    fun `single player gets rank one`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "Rahul")
            ),
            scores = mapOf(
                1 to 250
            )
        )

        assertEquals(1, result.size)
        assertEquals(1, result[0].rank)
        assertEquals(250, result[0].score)
    }

    @Test
    fun `players sorted by score descending`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "Rahul"),
                Player(2, "Aman"),
                Player(3, "John")
            ),
            scores = mapOf(
                1 to 150,
                2 to 300,
                3 to 200
            )
        )

        assertEquals(2, result[0].id)
        assertEquals(3, result[1].id)
        assertEquals(1, result[2].id)
    }

    @Test
    fun `highest score receives rank one`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "Rahul"),
                Player(2, "Aman")
            ),
            scores = mapOf(
                1 to 10,
                2 to 500
            )
        )

        assertEquals(1, result[0].rank)
        assertEquals(2, result[1].rank)
    }

    @Test
    fun `equal scores share same rank`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "Rahul"),
                Player(2, "Aman"),
                Player(3, "John")
            ),
            scores = mapOf(
                1 to 100,
                2 to 100,
                3 to 50
            )
        )

        assertEquals(1, result[0].rank)
        assertEquals(1, result[1].rank)
        assertEquals(3, result[2].rank)
    }

    @Test
    fun `missing score defaults to zero`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "Rahul"),
                Player(2, "Aman")
            ),
            scores = mapOf(
                1 to 100
            )
        )

        assertEquals(100, result[0].score)
        assertEquals(0, result[1].score)
    }

    @Test
    fun `all players receive ranks`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "A"),
                Player(2, "B"),
                Player(3, "C"),
                Player(4, "D")
            ),
            scores = mapOf(
                1 to 10,
                2 to 20,
                3 to 30,
                4 to 40
            )
        )

        assertEquals(1, result[0].rank)
        assertEquals(2, result[1].rank)
        assertEquals(3, result[2].rank)
        assertEquals(4, result[3].rank)
    }

    @Test
    fun `leaderboard size equals player count`() {

        val players = listOf(
            Player(1, "A"),
            Player(2, "B"),
            Player(3, "C"),
            Player(4, "D"),
            Player(5, "E")
        )

        val result = calculator.calculate(
            players = players,
            scores = mapOf()
        )

        assertEquals(players.size, result.size)
    }

    @Test
    fun `players keep their names`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "Rahul"),
                Player(2, "Aman")
            ),
            scores = mapOf(
                1 to 100,
                2 to 200
            )
        )

        assertEquals("Aman", result[0].name)
        assertEquals("Rahul", result[1].name)
    }

    @Test
    fun `negative scores are ranked correctly`() {

        val result = calculator.calculate(
            players = listOf(
                Player(1, "A"),
                Player(2, "B")
            ),
            scores = mapOf(
                1 to -50,
                2 to -10
            )
        )

        assertEquals(2, result[0].id)
        assertEquals(1, result[1].id)
    }
}