package com.example.model

import android.graphics.Bitmap

enum class ComicStyle(
    val id: String,
    val labelVi: String,
    val emoji: String,
    val subtitleVi: String,
    val artPromptDirective: String
) {
    DORAEMON(
        id = "doraemon",
        labelVi = "Kiểu Doraemon",
        emoji = "🤖",
        subtitleVi = "Đời thường hài hước · Mèo máy & bảo bối ở Phần Lan",
        artPromptDirective = "Classic 1980s retro Japanese slice-of-life manga style inspired by Doraemon: clean bold ink outlines, warm bright cel-shading colors, expressive cute round character designs (a cheerful Vietnamese student and a tiny blue-cyan helper robot cat in snowy Finland), comedic reactions, crisp 2x2 four-panel comic page layout with white gutters."
    ),
    DRAGON_BALL(
        id = "dragon_ball",
        labelVi = "Kiểu Songoku",
        emoji = "🐉",
        subtitleVi = "Phiêu lưu hành động · Luyện công phá đảo tiếng Phần Lan",
        artPromptDirective = "Classic 1990s shonen adventure manga style inspired by early Dragon Ball: dynamic action poses, energetic spiky-haired cheerful hero training in a snowy Nordic mountain adventure, vibrant retro color palette with bold speed lines and comic expressions, crisp 2x2 four-panel comic book page layout with white gutters."
    ),
    MINECRAFT(
        id = "minecraft",
        labelVi = "Kiểu Minecraft",
        emoji = "🧱",
        subtitleVi = "Thế giới khối vuông Voxel · Khám phá Phần Lan săn từ mới",
        artPromptDirective = "Vibrant colorful 3D Minecraft voxel comic book page style: chunky blocky characters exploring a snowy Finnish voxel village with birch trees, glowing emerald XP orbs, sauna house, and aurora sky, playful expressive voxel faces, crisp 2x2 four-panel comic book page layout with white borders."
    )
}

data class ComicPanel(
    val panelNumber: Int,
    val sceneDescriptionEn: String,
    val finnishDialogue: String,
    val vietnameseTranslation: String,
    val usedWords: List<String>
)

data class ComicChapter(
    val id: String,
    val episodeNumber: Int,
    val titleVi: String,
    val titleFi: String,
    val style: ComicStyle,
    val targetWords: List<String>,
    val panels: List<ComicPanel>,
    val recapForNextEpisode: String,
    val artworkBitmap: Bitmap? = null,
    val isGeneratingImage: Boolean = false,
    val imageError: String? = null
)

data class SmartCardScheduleItem(
    val wordId: String,
    val priorityScore: Int,
    val difficultyTagVi: String,
    val reasonVi: String
)

data class SmartDailyPlan(
    val headlineVi: String,
    val items: List<SmartCardScheduleItem>,
    val generatedByAi: Boolean
)
