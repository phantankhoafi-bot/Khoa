package com.example.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

const val DEFAULT_OPENROUTER_MODEL = "google/gemini-2.5-flash-lite"

data class OpenRouterModelPreset(
    val modelId: String,
    val labelVi: String,
    val noteVi: String
)

val OPENROUTER_MODEL_PRESETS = listOf(
    OpenRouterModelPreset(
        modelId = "google/gemini-2.5-flash-lite",
        labelVi = "Gemini 2.5 Flash-Lite",
        noteVi = "Siêu rẻ · Nhanh · JSON chuẩn"
    ),
    OpenRouterModelPreset(
        modelId = "google/gemini-2.5-flash",
        labelVi = "Gemini 2.5 Flash",
        noteVi = "Cân bằng · Rất giỏi tiếng Phần Lan"
    ),
    OpenRouterModelPreset(
        modelId = "deepseek/deepseek-chat-v3-0324",
        labelVi = "DeepSeek V3",
        noteVi = "Giá cực mềm · Mổ xẻ chi tiết"
    ),
    OpenRouterModelPreset(
        modelId = "openai/gpt-4o-mini",
        labelVi = "GPT-4o Mini",
        noteVi = "Ổn định · Giải thích tiếng Việt mượt"
    ),
    OpenRouterModelPreset(
        modelId = "anthropic/claude-3.5-haiku",
        labelVi = "Claude 3.5 Haiku",
        noteVi = "Ngữ pháp tinh tế"
    ),
    OpenRouterModelPreset(
        modelId = "meta-llama/llama-3.3-70b-instruct:free",
        labelVi = "Llama 3.3 70B (Free)",
        noteVi = "Miễn phí trên OpenRouter"
    )
)

data class OpenRouterConfig(
    val apiKey: String = "",
    val modelId: String = DEFAULT_OPENROUTER_MODEL,
    val enabledForArticleAnalysis: Boolean = true,
    val enabledForOtherFeatures: Boolean = true
) {
    val sanitizedApiKey: String
        get() = sanitizeHeaderToken(apiKey)

    val effectiveModelId: String
        get() = modelId.trim().ifBlank { DEFAULT_OPENROUTER_MODEL }

    val hasKey: Boolean
        get() = sanitizedApiKey.isNotEmpty()

    val shortModelLabel: String
        get() = effectiveModelId.substringAfter('/').ifBlank { effectiveModelId }

    fun shouldUseForArticleAnalysis(): Boolean = hasKey && enabledForArticleAnalysis

    fun shouldUseForOtherFeatures(): Boolean = hasKey && enabledForOtherFeatures

    companion object {
        private val CONTROL_CHARS = Regex("[\\r\\n\\t\\u0000-\\u001F\\u007F]")

        fun sanitizeHeaderToken(raw: String): String =
            raw.trim().replace(CONTROL_CHARS, "")
    }
}

/**
 * Stores the user's own OpenRouter API key & routing preferences strictly on-device
 * in MODE_PRIVATE SharedPreferences (never synced to Firestore or logged).
 */
class OpenRouterConfigStore(context: Context) {

    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _config = MutableStateFlow(loadInternal())
    val config: StateFlow<OpenRouterConfig> = _config.asStateFlow()

    private fun loadInternal(): OpenRouterConfig {
        val rawKey = prefs.getString(KEY_API_KEY, "").orEmpty()
        val rawModel = prefs.getString(KEY_MODEL_ID, DEFAULT_OPENROUTER_MODEL).orEmpty()
        return OpenRouterConfig(
            apiKey = OpenRouterConfig.sanitizeHeaderToken(rawKey),
            modelId = rawModel.trim().ifBlank { DEFAULT_OPENROUTER_MODEL },
            enabledForArticleAnalysis = prefs.getBoolean(KEY_USE_ARTICLE, true),
            enabledForOtherFeatures = prefs.getBoolean(KEY_USE_OTHERS, true)
        )
    }

    fun save(
        apiKey: String,
        modelId: String,
        enabledForArticleAnalysis: Boolean,
        enabledForOtherFeatures: Boolean
    ): OpenRouterConfig {
        val cleanedKey = OpenRouterConfig.sanitizeHeaderToken(apiKey)
        val cleanedModel = modelId.trim().ifBlank { DEFAULT_OPENROUTER_MODEL }
        prefs.edit()
            .putString(KEY_API_KEY, cleanedKey)
            .putString(KEY_MODEL_ID, cleanedModel)
            .putBoolean(KEY_USE_ARTICLE, enabledForArticleAnalysis)
            .putBoolean(KEY_USE_OTHERS, enabledForOtherFeatures)
            .apply()
        val updated = OpenRouterConfig(
            apiKey = cleanedKey,
            modelId = cleanedModel,
            enabledForArticleAnalysis = enabledForArticleAnalysis,
            enabledForOtherFeatures = enabledForOtherFeatures
        )
        _config.value = updated
        return updated
    }

    fun clear() {
        prefs.edit().clear().apply()
        _config.value = OpenRouterConfig()
    }

    companion object {
        private const val PREFS_NAME = "suomipro_openrouter_byok_prefs"
        private const val KEY_API_KEY = "or_api_key"
        private const val KEY_MODEL_ID = "or_model_id"
        private const val KEY_USE_ARTICLE = "or_use_article_analysis"
        private const val KEY_USE_OTHERS = "or_use_other_features"
    }
}
