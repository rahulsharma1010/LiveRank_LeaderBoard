package com.battlebucks.featureleaderboard.ui.rankBadge

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun RankBadge(
    rank: Int,
    modifier: Modifier = Modifier
) {

    val infinite = rememberInfiniteTransition(label = "rank")

    val scale by infinite.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    when (rank) {

        1 -> MedalBadge(
            emoji = "🥇",
            modifier = modifier.scale(scale)
        )

        2 -> MedalBadge(
            emoji = "🥈",
            modifier = modifier.scale(scale)
        )

        3 -> MedalBadge(
            emoji = "🥉",
            modifier = modifier.scale(scale)
        )

        else -> NumberBadge(
            rank = rank,
            modifier = modifier
        )
    }
}

@Composable
private fun MedalBadge(
    emoji: String,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier.size(42.dp),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = emoji,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Composable
private fun NumberBadge(
    rank: Int,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(38.dp)
            .background(
                Color(0xFFFF9800),
                CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = rank.toString(),
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}