package com.battlebucks.featureleaderboard.ui.header

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.battlebucks.model.LeaderboardPlayer

@Composable
fun HeaderCard(
    players: List<LeaderboardPlayer>,
    modifier: Modifier = Modifier
) {

    val leader = players.firstOrNull()

    val infiniteTransition = rememberInfiniteTransition(label = "")

    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    val liveColor by animateColorAsState(
        targetValue = Color(0xFF4CAF50),
        label = ""
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {

        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFFFFA726),
                            Color(0xFFF57C00),
                            Color(0xFFE65100)
                        )
                    )
                )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp)
            ) {

                HeaderTopRow(alpha, liveColor)

                Spacer(modifier = Modifier.height(10.dp))

                HorizontalDivider(
                    color = Color.White.copy(alpha = .2f)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    HeaderStat(
                        icon = Icons.Default.Groups,
                        title = "Players",
                        value = players.size.toString()
                    )

                    HeaderStat(
                        icon = Icons.Default.Person,
                        title = "Leader",
                        value = leader?.name ?: "-"
                    )

                    HeaderStat(
                        icon = Icons.Default.Star,
                        title = "Score",
                        value = leader?.score?.toString() ?: "0"
                    )
                }
            }
        }
    }
}