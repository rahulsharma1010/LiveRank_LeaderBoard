package com.battlebucks.featureleaderboard.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MovementArrow(
    currentRank: Int,
    previousRank: Int,
    modifier: Modifier = Modifier
) {

    val scale = remember {
        Animatable(1f)
    }


    val movement = previousRank - currentRank

    LaunchedEffect(currentRank) {

        if (movement != 0) {

            scale.snapTo(1.4f)

            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.35f,
                    stiffness = 350f
                )
            )
        }
    }

    Box(
        modifier = modifier
            .size(26.dp)
            .scale(scale.value),
        contentAlignment = Alignment.Center
    ) {

        when {

            movement > 0 -> {

                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = "Rank Up",
                    tint = Color(0xFF4CAF50)
                )
            }

            movement < 0 -> {

                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Rank Down",
                    tint = Color(0xFFF44336)
                )
            }

            else -> {

                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "No Change",
                    tint = Color.Gray
                )
            }
        }
    }
}