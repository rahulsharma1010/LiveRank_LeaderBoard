package com.battlebucks.featureleaderboard.ui.effects

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.highlightAnimation(
    highlighted: Boolean
): Modifier {

    val alpha = remember {
        Animatable(0f)
    }

    LaunchedEffect(highlighted) {

        if (highlighted) {

            alpha.snapTo(0.85f)

            alpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(
                    durationMillis = 900,
                    easing = FastOutSlowInEasing
                )
            )
        }
    }

    val color = animateColorAsState(
        targetValue = if (highlighted)
            Color(0xFFFFB300)
        else
            Color.Transparent,
        label = "highlightColor"
    )

    return this
        .graphicsLayer {
            this.alpha = 1f
        }
        .background(
            color = color.value.copy(alpha = alpha.value),
            shape = RoundedCornerShape(20.dp)
        )
}