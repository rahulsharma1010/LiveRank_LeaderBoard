package com.battlebucks.featureleaderboard.ui.effects

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.glowEffect(
    highlighted: Boolean,
    rank: Int
): Modifier {

    val glowColor = when {

        highlighted ->
            Color(0xFFFF9800)

        rank == 1 ->
            Color(0xFFFFD700)

        rank == 2 ->
            Color(0xFFC0C0C0)

        rank == 3 ->
            Color(0xFFCD7F32)

        else ->
            Color.Transparent
    }

    val animatedColor = animateColorAsState(
        targetValue = glowColor,
        label = "glowColor"
    )

    val elevation = animateDpAsState(
        targetValue = when {

            highlighted -> 18.dp

            rank <= 3 -> 10.dp

            else -> 2.dp
        },
        label = "glowElevation"
    )

    return this
        .shadow(
            elevation = elevation.value,
            shape = RoundedCornerShape(20.dp),
            ambientColor = animatedColor.value,
            spotColor = animatedColor.value
        )
        .border(
            BorderStroke(
                width = if (highlighted || rank <= 3) 2.dp else 1.dp,
                color = if (highlighted || rank <= 3)
                    animatedColor.value
                else
                    Color(0x33FFFFFF)
            ),
            RoundedCornerShape(20.dp)
        )
}