package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CreatorAnalytics
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta
import com.example.ui.theme.BhonduPurple
import com.example.ui.theme.BhonduYellow

@Composable
fun CreatorStudioScreen(
    analytics: CreatorAnalytics,
    onBack: () -> Unit
) {
    var showPayoutDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("creator_studio_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("BHONDU Creator Studio", fontSize = 18.sp, fontWeight = FontWeight.Black)
                    Text("Monetization & Analytics Dashboard", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF10B981).copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "● MONETIZED",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color(0xFF10B981),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        // Bento Earnings Highlight Card
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, BhonduCyan.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text("Total Estimated Earnings", fontSize = 12.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$${analytics.estimatedEarnings}",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        color = BhonduCyan
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Coins Balance: ${analytics.coinsBalance} 🪙",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhonduYellow
                        )

                        Button(
                            onClick = { showPayoutDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BhonduCyan, contentColor = Color.Black)
                        ) {
                            Text("Withdraw", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Bento 2x2 Metric Matrix
        item {
            Text("PERFORMANCE METRICS", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = BhonduMagenta)
            Spacer(modifier = Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricBentoTile(title = "Monthly Reach", value = "${analytics.reachMonthly}", icon = Icons.Default.Visibility, color = BhonduCyan, modifier = Modifier.weight(1f))
                    MetricBentoTile(title = "Total Video Views", value = "${analytics.totalViews}", icon = Icons.Default.PlayCircle, color = BhonduMagenta, modifier = Modifier.weight(1f))
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricBentoTile(title = "Engagement Rate", value = "${analytics.engagementRate}%", icon = Icons.Default.ThumbUp, color = Color(0xFFF59E0B), modifier = Modifier.weight(1f))
                    MetricBentoTile(title = "Fan Subscribers", value = "${analytics.fanSubscribers}", icon = Icons.Default.CardMembership, color = BhonduPurple, modifier = Modifier.weight(1f))
                }
            }
        }
    }

    if (showPayoutDialog) {
        AlertDialog(
            onDismissRequest = { showPayoutDialog = false },
            title = { Text("Request Earnings Payout", fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "You are withdrawing $${analytics.estimatedEarnings} to your registered Bank/PayPal account. Funds will arrive within 2-3 business days.",
                    fontSize = 13.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = { showPayoutDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = BhonduCyan, contentColor = Color.Black)
                ) {
                    Text("Confirm Payout")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPayoutDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
fun MetricBentoTile(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Black)
            Text(title, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
