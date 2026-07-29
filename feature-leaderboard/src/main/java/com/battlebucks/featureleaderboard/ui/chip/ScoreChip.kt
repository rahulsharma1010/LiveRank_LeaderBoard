package com.battlebucks.featureleaderboard.ui.chip

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ScoreChip(
    score: Int,
    previousScore: Int,
    modifier: Modifier = Modifier
) {

    val increased = score > previousScore

    val scale by animateFloatAsState(
        targetValue = if (increased) 1.08f else 1f,
        label = "scoreScale"
    )

    Box(
        modifier = modifier.wrapContentSize(),
        contentAlignment = Alignment.Center
    ) {

        FloatingScore(
            visible = increased,
            amount = score - previousScore
        )

        ScoreBackground(
            modifier = Modifier.scale(scale)
        ) {

            AnimatedScore(score)
        }
    }
}

@Composable
private fun ScoreBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {

    Box(
        modifier = modifier
            .background(
                brush = Brush.horizontalGradient(
                    listOf(
                        Color(0xFFFFD54F),
                        Color(0xFFFFA000)
                    )
                ),
                shape = RoundedCornerShape(18.dp)
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = .7f),
                shape = RoundedCornerShape(18.dp)
            ),
        contentAlignment = Alignment.Center
    ) {

        Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            content()
        }
    }
}

@Composable
private fun AnimatedScore(
    score: Int
) {

    AnimatedContent(
        targetState = score,
        transitionSpec = {

            slideInVertically { it } + fadeIn() togetherWith
                    slideOutVertically { -it } + fadeOut() using
                    SizeTransform(false)

        },
        label = "scoreAnimation"
    ) { value ->

        Text(
            text = value.toString(),
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun FloatingScore(
    visible: Boolean,
    amount: Int
) {

    AnimatedVisibility(
        visible = visible && amount > 0,
        enter = slideInVertically { it } + fadeIn(),
        exit = slideOutVertically { -it } + fadeOut()
    ) {

        Text(
            text = "+$amount",
            color = Color(0xFF4CAF50),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelLarge
        )
    }
}