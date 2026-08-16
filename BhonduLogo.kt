package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta

@Composable
fun BhonduLogo(
    modifier: Modifier = Modifier,
    size: Dp = 100.dp,
    showTagline: Boolean = true,
    compact: Boolean = false
) {
    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_alpha"
    )

    if (compact) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.testTag("compact_bhondu_logo")
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .shadow(8.dp, RoundedCornerShape(10.dp), ambientColor = BhonduCyan, spotColor = BhonduMagenta)
                    .clip(RoundedCornerShape(10.dp))
                    .border(
                        1.5.dp,
                        Brush.linearGradient(listOf(BhonduCyan, BhonduMagenta)),
                        RoundedCornerShape(10.dp)
                    )
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bhondu_logo),
                    contentDescription = "BHONDU Logo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "BHONDU",
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    letterSpacing = 1.2.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "CONNECT • SHARE • BELONG",
                    fontWeight = FontWeight.Bold,
                    fontSize = 7.5.sp,
                    letterSpacing = 0.5.sp,
                    color = BhonduMagenta
                )
            }
        }
    } else {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.testTag("full_bhondu_logo")
        ) {
            Box(
                modifier = Modifier
                    .size(size)
                    .shadow(
                        16.dp,
                        RoundedCornerShape(24.dp),
                        ambientColor = BhonduCyan.copy(alpha = glowAlpha),
                        spotColor = BhonduMagenta.copy(alpha = glowAlpha)
                    )
                    .clip(RoundedCornerShape(24.dp))
                    .border(
                        2.5.dp,
                        Brush.linearGradient(listOf(BhonduCyan, BhonduMagenta)),
                        RoundedCornerShape(24.dp)
                    )
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bhondu_logo),
                    contentDescription = "BHONDU Official Logo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "BHONDU",
                fontWeight = FontWeight.Black,
                fontSize = 28.sp,
                letterSpacing = 2.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (showTagline) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "CONNECT • SHARE • BELONG",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 11.sp,
                    letterSpacing = 1.5.sp,
                    color = BhonduMagenta
                )
            }
        }
    }
}
