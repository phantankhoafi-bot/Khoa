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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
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
 * Tactile 3D Minecraft-inspired blocky card with a chunky bottom lip and crisp pixel-clean bevel.
 */
@Composable
fun VoxelBlockCard(
    modifier: Modifier = Modifier,
    accentColor: Color = SuomiBorder,
    containerColor: Color = SuomiSurfaceCard,
    shadowLipColor: Color = Color(0xFF050A11),
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(shadowLipColor)
            .padding(bottom = 4.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = containerColor,
            border = BorderStroke(2.dp, accentColor.copy(alpha = 0.72f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                content = content
            )
        }
    }
}

/**
 * Segmented glowing green Minecraft XP bar.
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
 * Lively Minecraft Voxel Nordic Hero Banner showing Level, XP, Saved Word Emeralds & Finnish Village artwork.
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
            .background(Color(0xFF050A11))
            .padding(bottom = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(148.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_voxel_nordic_world_1798066198308),
                contentDescription = "Thế giới khối vuông học tiếng Phần Lan",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x3307111C),
                                Color(0xD907111C)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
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
                            text = "🧱 LVL $craftLevel · $levelCode",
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
                                text = "💎 $totalWords từ",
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
                                text = "⚡ $totalXp XP",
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
 * Vibrant Voxel Comic Studio Header Banner for the AI Doraemon/Songoku Manga Studio tab.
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
            .background(Color(0xFF050A11))
            .padding(bottom = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(142.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_voxel_comic_studio_1798066199510),
                contentDescription = "Xưởng vẽ truyện tranh AI từ mới",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0x2208101C), Color(0xE008101C))
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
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
                            text = "🎨 XƯỞNG TRUYỆN TRANH AI",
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
                            text = "📖 $chaptersCount trang · 💎 $wordsAvailable từ",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = SuomiTealBright,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = "Biến 10 từ mới thành trang truyện Doraemon / Songoku!",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Mỗi lần nạp từ mới, AI vẽ nối tiếp sang Trang 1 → Trang 2 → Trang 3...",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1)
                    )
                }
            }
        }
    }
}
