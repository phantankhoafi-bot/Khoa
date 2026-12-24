package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi

val VoxelGrassGreen = Color(0xFF4ADE80)
val VoxelGrassDark = Color(0xFF15803D)
val VoxelDiamond = Color(0xFF38BDF8)
val VoxelDiamondDark = Color(0xFF0369A1)
val VoxelGold = Color(0xFFFACC15)
val VoxelAmethyst = Color(0xFFC084FC)
val VoxelObsidian = Color(0xFF0F1926)
val VoxelStone = Color(0xFF1A2A3B)

/**
 * Tactile Nordic elevated card with subtle bottom depth lip and crisp border.
 */
@Composable
fun VoxelBlockCard(
    modifier: Modifier = Modifier,
    accentColor: Color = SuomiBorder,
    containerColor: Color = SuomiSurfaceCard,
    shadowLipColor: Color = Color(0xFF0A192B),
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(shadowLipColor)
            .padding(bottom = 2.5.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(13.dp),
            color = containerColor,
            border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                content = content
            )
        }
    }
}

/**
 * Segmented aurora progress bar.
 */
@Composable
fun VoxelSegmentedXpBar(
    progress: Float,
    modifier: Modifier = Modifier,
    segments: Int = 12,
    activeColor: Color = VoxelGrassGreen
) {
    val filledCount = (progress.coerceIn(0f, 1f) * segments).toInt()
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        for (i in 0 until segments) {
            val isLit = i < filledCount
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(if (isLit) activeColor else Color(0xFF1E293B))
            )
        }
    }
}

/**
 * Original Scandinavian editorial aurora banner that scales cleanly under large system fonts (1.5x–2.0x).
 */
@Composable
fun NordicHeroBanner(
    badgeText: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .heightIn(min = 128.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_nordic_aurora_banner_1798103123596),
            contentDescription = "Cảnh hồ Bắc Âu dưới cực quang",
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0x4407111C), Color(0xE607111C))
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = VoxelGrassDark.copy(alpha = 0.92f),
                border = BorderStroke(1.dp, VoxelGrassGreen)
            ) {
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFE2E8F0)
            )
        }
    }
}

/**
 * Original Nordic Aurora Learning Hero Banner showing Level, XP & Saved Words (large-font-safe).
 */
@Composable
fun VoxelWorldHeroBanner(
    levelCode: String,
    totalWords: Int,
    sessionXp: Int,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    val totalXp = totalWords * 20 + sessionXp
    val craftLevel = (totalXp / 100) + 1
    val xpInCurrentLevel = totalXp % 100
    val xpFraction = xpInCurrentLevel / 100f

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF0A192B))
            .padding(bottom = 2.5.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 122.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_nordic_aurora_banner_1798103123596),
                contentDescription = "Cảnh thiên nhiên Phần Lan dưới cực quang",
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x3D07111C),
                                Color(0xE607111C)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = VoxelGrassDark.copy(alpha = 0.92f),
                        border = BorderStroke(1.5.dp, VoxelGrassGreen)
                    ) {
                        Text(
                            text = "CẤP $craftLevel · $levelCode",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xCC0C2438),
                            border = BorderStroke(1.dp, VoxelDiamond)
                        ) {
                            Text(
                                text = "$totalWords từ",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = VoxelDiamond,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xCC2C1D04),
                            border = BorderStroke(1.dp, VoxelGold)
                        ) {
                            Text(
                                text = "$totalXp XP",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = VoxelGold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        VoxelSegmentedXpBar(
                            progress = xpFraction,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "$xpInCurrentLevel/100 XP",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = VoxelGrassGreen
                        )
                    }
                }
            }
        }
    }
}

/**
 * Original Scandinavian Watercolor Comic Studio Header Banner (large-font-safe).
 */
@Composable
fun VoxelComicStudioBanner(
    chaptersCount: Int,
    wordsAvailable: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF0A192B))
            .padding(bottom = 2.5.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 122.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_nordic_comic_banner_1798103127874),
                contentDescription = "Góc sáng tác truyện tranh học tiếng Phần Lan",
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0x3308101C), Color(0xEB08101C))
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = SuomiVioletAi.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, VoxelAmethyst)
                    ) {
                        Text(
                            text = "XƯỞNG TRUYỆN TRANH AI",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xCC0C2438),
                        border = BorderStroke(1.dp, SuomiTealBright)
                    ) {
                        Text(
                            text = "$chaptersCount trang · $wordsAvailable từ",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = SuomiTealBright,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Truyện tranh 4 khung Mèo Lumi & Minh từ vựng mới!",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "AI viết thoại Phần–Việt + Prompt 2×2 đồng nhất để copy vẽ & tải ảnh lên.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE2E8F0)
                    )
                }
            }
        }
    }
}
