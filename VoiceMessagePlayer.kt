package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta

@Composable
fun VoiceMessagePlayer(
    durationSec: Int = 15,
    isSenderMe: Boolean = false
) {
    var isPlaying by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0.35f) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .width(220.dp)
            .padding(vertical = 4.dp)
    ) {
        IconButton(
            onClick = { isPlaying = !isPlaying },
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (isSenderMe) Color.White else BhonduCyan)
        ) {
            Icon(
                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (isPlaying) "Pause" else "Play",
                tint = if (isSenderMe) BhonduMagenta else Color.Black,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(modifier = Modifier.weight(1f)) {
            // Simulated waveform bars
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(2.5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val barHeights = listOf(8, 14, 22, 16, 26, 12, 18, 24, 10, 20, 14, 28, 16, 8)
                barHeights.forEachIndexed { index, height ->
                    val played = (index.toFloat() / barHeights.size) <= progress
                    Box(
                        modifier = Modifier
                            .width(3.dp)
                            .height(height.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(
                                if (played) {
                                    if (isSenderMe) Color.White else BhonduCyan
                                } else {
                                    Color.Gray.copy(alpha = 0.5f)
                                }
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "0:${durationSec.toString().padStart(2, '0')}",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSenderMe) Color.White.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun EndToEndEncryptionBanner(
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = BhonduCyan.copy(alpha = 0.08f),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = "Encrypted",
                tint = BhonduCyan,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Messages are end-to-end encrypted with BHONDU Shield 🔒",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = BhonduCyan
            )
        }
    }
}
