package com.example.model

/**
 * Original character bible repeated verbatim in EVERY generated English image prompt
 * so all comic pages maintain consistent character design, colors, and proportions
 * with 100% original characters (zero resemblance to any third-party franchise).
 */
const val ORIGINAL_CHARACTER_BIBLE_EN: String =
    "RECURRING ORIGINAL CHARACTERS (keep identical appearance, colors, and proportions in every panel and every page): " +
        "1) LUMI THE NORDIC CAT (original mascot): a fluffy, plump warm ginger-orange and cream tabby cat with tufted lynx-like ears, bright emerald-green eyes, a tiny dark brown nose, a fluffy striped tail, wearing a cozy forest-green knitted wool scarf with white snowflake stitches and a small tan leather shoulder satchel on its side. " +
        "2) MINH (original companion): a cheerful young Vietnamese learner with short tousled jet-black hair, round dark-rimmed glasses, wearing a warm ochre-yellow hooded Nordic raincoat over a charcoal sweater, dark denim trousers, and waterproof hiking boots."

enum class ComicStyle(
    val id: String,
    val labelVi: String,
    val emoji: String,
    val subtitleVi: String,
    val artStyleLockEn: String
) {
    MEO_U_RETRO(
        id = "meo_u_retro",
        labelVi = "Mèo Lumi Cổ Điển",
        emoji = "🐱",
        subtitleVi = "Truyện tranh đời thường ấm áp · Nét mực rõ, màu Bắc Âu dịu mắt",
        artStyleLockEn = "Consistent warm European-Nordic band-dessinee comic book illustration style: clean medium-bold dark charcoal ink outlines, flat-cel warm daylight palette (snow whites, birch golds, pine greens, warm terracotta), expressive charming comedic reactions."
    ),
    MEO_U_ACTION(
        id = "meo_u_action",
        labelVi = "Mèo Lumi Phiêu Lưu",
        emoji = "⚡",
        subtitleVi = "Phiêu lưu khám phá sinh động · Góc máy động, màu sắc rực rỡ",
        artStyleLockEn = "Consistent energetic adventure graphic novel illustration style: crisp dynamic ink lines, vibrant crisp cel-shading colors, playful kinetic framing and expressive comedic poses set in snowy Nordic towns, birch trails, and cozy lakeside cabins."
    ),
    MEO_U_WATERCOLOR(
        id = "meo_u_watercolor",
        labelVi = "Mèo Lumi Màu Nước",
        emoji = "🎨",
        subtitleVi = "Tranh màu nước thủ công Bắc Âu · Ánh sáng cực quang trong trẻo",
        artStyleLockEn = "Consistent hand-painted Scandinavian storybook watercolor and ink illustration style: soft textured watercolor washes, delicate dark sepia ink contours, glowing aurora mint and midnight cobalt skies, warm lantern light on snow."
    );

    companion object {
        fun fromId(id: String?): ComicStyle = when (id) {
            "meo_u_voxel", "meo_u_watercolor" -> MEO_U_WATERCOLOR
            else -> entries.firstOrNull { it.id == id } ?: MEO_U_RETRO
        }
    }
}

data class ComicPanel(
    val panelNumber: Int,
    val settingEn: String,
    val actionEn: String,
    val expressionEn: String,
    val cameraAngleEn: String,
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
    val englishImagePrompt: String,
    val recapForNextEpisode: String,
    val attachedImagePath: String? = null
)
