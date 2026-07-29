package com.battlebucks.featureleaderboard.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.battlebucks.featureleaderboard.ui.avtar.PlayerAvatar
import com.battlebucks.featureleaderboard.ui.chip.ScoreChip
import com.battlebucks.featureleaderboard.ui.effects.glowEffect
import com.battlebucks.featureleaderboard.ui.effects.highlightAnimation
import com.battlebucks.featureleaderboard.ui.rankBadge.RankBadge
import com.battlebucks.model.LeaderboardPlayer
import kotlinx.coroutines.delay

@Composable
fun LeaderboardRow(
    player: LeaderboardPlayer,
    modifier: Modifier = Modifier
) {

    /**
     * Previous values used for animations
     */
    var previousScore by remember(player.id) {
        mutableIntStateOf(player.score)
    }

    var previousRank by remember(player.id) {
        mutableIntStateOf(player.rank)
    }

    /**
     * Detect changes
     */
    val scoreChanged = player.score != previousScore
    val rankChanged = player.rank != previousRank

    /**
     * Highlight row whenever score changes
     */
    var highlighted by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(player.rank) {

        if (previousRank != player.rank) {

            delay(600)

            previousRank = player.rank
        }
    }


    LaunchedEffect(player.score) {

        if (player.score != previousScore) {

            highlighted = true

            previousScore = player.score

            delay(800)

            highlighted = false
        }
    }

    /**
     * Save latest rank
     */
//    LaunchedEffect(player.rank) {
//        previousRank = player.rank
//    }

    /**
     * Entire row pops a little when updated
     */
    val rowScale by animateFloatAsState(
        targetValue = if (scoreChanged || rankChanged) 1.02f else 1f,
        label = "rowScale"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)

            // Pop animation
            .scale(rowScale)

            // Golden flash
            .highlightAnimation(
                highlighted = highlighted
            )

            // Animated glow
            .glowEffect(
                highlighted = highlighted,
                rank = player.rank
            ),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1F1F1F)
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),

        shape = MaterialTheme.shapes.extraLarge

    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 14.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            /**
             * Rank Badge
             */
            RankBadge(
                rank = player.rank
            )

            Spacer(
                modifier = Modifier.width(14.dp)
            )

            /**
             * Avatar
             */
            PlayerAvatar(
                name = player.name,
                isHighlighted = highlighted
            )

            Spacer(
                modifier = Modifier.width(14.dp)
            )

            /**
             * Player Information
             */
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = player.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(
                        modifier = Modifier.width(6.dp)
                    )

                    /**
                     * Crown for #1
                     */
                    if (player.rank == 1) {

                        Text(
                            text = "👑",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Rank #${player.rank}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.LightGray
                    )

                    Spacer(
                        modifier = Modifier.width(8.dp)
                    )

                    /**
                     * Up / Down Indicator
                     */
                    MovementArrow(
                        currentRank = player.rank,
                        previousRank = previousRank
                    )
                }
            }

            Spacer(
                modifier = Modifier.width(12.dp)
            )

            /**
             * Animated Score
             */
            ScoreChip(
                score = player.score,
                previousScore = previousScore
            )
        }
    }
}