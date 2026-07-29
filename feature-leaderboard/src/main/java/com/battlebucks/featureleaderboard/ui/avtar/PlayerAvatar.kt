package com.battlebucks.featureleaderboard.ui.avtar


import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@Composable
fun PlayerAvatar(
    name: String,
    isHighlighted: Boolean,
    modifier: Modifier = Modifier
) {

    val scale by animateFloatAsState(
        targetValue = if (isHighlighted) 1.1f else 1f,
        label = "avatarScale"
    )

    val colors = avatarGradient(name)

    Box(
        modifier = modifier
            .scale(scale)
            .size(54.dp),
        contentAlignment = Alignment.Center
    ) {

        AvatarCircle(
            name = name,
            colors = colors
        )

        OnlineIndicator(
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
private fun AvatarCircle(
    name: String,
    colors: List<Color>
) {

    Box(
        modifier = Modifier
            .size(52.dp)
            .background(
                brush = Brush.linearGradient(colors),
                shape = CircleShape
            )
            .border(
                width = 2.dp,
                color = Color.White.copy(alpha = .9f),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = initials(name),
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun OnlineIndicator(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(14.dp)
            .background(
                Color(0xFF4CAF50),
                CircleShape
            )
            .border(
                width = 2.dp,
                color = Color.White,
                shape = CircleShape
            )
    )
}

private fun initials(name: String): String {

    val parts = name
        .trim()
        .split(" ")

    return when {

        parts.size >= 2 ->
            "${parts[0].first()}${parts[1].first()}"

        parts.isNotEmpty() ->
            parts[0].take(2)

        else -> "?"
    }.uppercase()
}

private fun avatarGradient(
    name: String
): List<Color> {

    return when (name.hashCode().mod(6)) {

        0 -> listOf(
            Color(0xFFFF9800),
            Color(0xFFFF5722)
        )

        1 -> listOf(
            Color(0xFF42A5F5),
            Color(0xFF1565C0)
        )

        2 -> listOf(
            Color(0xFF66BB6A),
            Color(0xFF2E7D32)
        )

        3 -> listOf(
            Color(0xFFAB47BC),
            Color(0xFF6A1B9A)
        )

        4 -> listOf(
            Color(0xFFFFC107),
            Color(0xFFFF8F00)
        )

        else -> listOf(
            Color(0xFFEF5350),
            Color(0xFFC62828)
        )
    }
}