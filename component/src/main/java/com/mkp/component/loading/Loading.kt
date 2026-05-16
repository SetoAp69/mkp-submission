package com.mkp.component.loading

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mkp.component.theme.theme


@Composable
fun ShimmerEffect(
    width: Dp = 60.dp,
    height: Dp = 14.dp,
    durationMillis: Int = 500,
) {
    val transition = rememberInfiniteTransition(label = "shimmerColor")

    val translateAnimation = transition.animateFloat(
        initialValue = 0f,
        targetValue = (durationMillis).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = durationMillis,
                easing = LinearEasing,
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shimmerColor"
    )


    val brush = SolidColor(
        value = theme.textFieldContainerDisabled.copy(alpha = (translateAnimation.value / 1000) + 0.2f)
    )

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .size(width, height),
    ) {
        Spacer(
            modifier = Modifier
                .matchParentSize()
                .background(brush)
        )
    }

}

@Composable
fun LoadingOverlay(showLoading: Boolean) {
    if (showLoading) {
        Dialog(
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            ),
            onDismissRequest = {}
        ) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF150E1D).copy(alpha = 0.8F))
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                LoadingAnimation()
            }
        }
    }
}

@Composable
fun LoadingAnimation() {
    CircularProgressIndicator(
        color = theme.primary,
        strokeWidth = 4.dp
    )
}