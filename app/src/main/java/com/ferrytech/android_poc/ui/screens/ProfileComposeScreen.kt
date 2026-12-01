package com.ferrytech.android_poc.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class TopicStatus(val label: String) {
    COMPLETED("Completed"),
    LEARNING("Learning")
}

data class JourneyTopic(
    val id: Int,
    val title: String,
    val status: TopicStatus
)

// Palette tuned to match the dark card UI in the screenshot
private val ScreenBg = Color(0xFF050608)
private val CardBg = Color(0xFF0A0C10)
private val CardBorder = Color(0xFF1E222B)
private val DividerColor = Color(0xFF161920)
private val GreenAccent = Color(0xFF22C55E)
private val BadgeBg = Color(0xFFDCE8FA)
private val BadgeText = Color(0xFF2563EB)
private val CheckBoxBg = Color(0xFFDDF5E7)
private val CheckIconTint = Color(0xFF16A34A)
private val MutedText = Color(0xFF9CA3AF)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AndroidJourneyScreen(
    modifier: Modifier = Modifier
) {
    val learningTags = remember {
        listOf("Java", "Kotlin", "Android", "Compose")
    }

    val topics = remember {
        listOf(
            JourneyTopic(1, "Activity Lifecycle", TopicStatus.COMPLETED),
            JourneyTopic(2, "Intents", TopicStatus.COMPLETED),
            JourneyTopic(3, "Broadcast Receiver", TopicStatus.COMPLETED),
            JourneyTopic(4, "Services", TopicStatus.COMPLETED),
            JourneyTopic(5, "Content Provider", TopicStatus.COMPLETED),
            JourneyTopic(6, "Compose Basics", TopicStatus.LEARNING),
            JourneyTopic(7, "Layouts & Modifiers", TopicStatus.LEARNING)
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBg)
            .padding(12.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(18.dp),
            color = CardBg,
            border = BorderStroke(1.dp, CardBorder)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 22.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "header") {
                    Text(
                        text = "My Android Journey 📱",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Learning Topics",
                        color = GreenAccent,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        learningTags.forEach { tag ->
                            TopicPill(label = tag)
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = DividerColor
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Completed & Current Topics",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(2.dp))
                }

                items(
                    items = topics,
                    key = { it.id }
                ) { topic ->
                    TopicStatusRow(topic = topic)
                }
            }
        }
    }
}

@Composable
private fun TopicPill(label: String) {
    Surface(
        shape = CircleShape,
        color = BadgeBg
    ) {
        Text(
            text = label,
            color = BadgeText,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        )
    }
}

@Composable
private fun TopicStatusRow(topic: JourneyTopic) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = CardBg,
        border = BorderStroke(1.dp, CardBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(color = CheckBoxBg, shape = RoundedCornerShape(7.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = topic.status.label,
                    tint = CheckIconTint,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = topic.title,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = topic.status.label,
                color = MutedText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 640, heightDp = 520)
@Composable
private fun AndroidJourneyScreenPreview() {
    MaterialTheme {
        AndroidJourneyScreen()
    }
}

