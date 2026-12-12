package Utility



import android.graphics.Color
import android.graphics.Typeface
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.widget.TextView
import androidx.annotation.ColorInt

/**
 * Renders Arabic text on line 1 (with optional custom Typeface) and smaller,
 * muted English text on line 2 inside any TextView.
 */
fun TextView.setBilingualText(
    arabicText: String?,
    englishText: String?,
    arabicTypeface: Typeface? = null,
    scale: Float = 0.62f,
    @ColorInt englishColor: Int = Color.parseColor("#8A8A8A")
) {
    if (arabicTypeface != null) {
        this.typeface = arabicTypeface
    }

    val cleanArabic = arabicText.orEmpty()
    val cleanEnglish = englishText?.trim().orEmpty()

    if (cleanEnglish.isEmpty()) {
        this.text = cleanArabic
        return
    }

    if (cleanArabic.isEmpty()) {
        this.text = cleanEnglish
        return
    }

    val combined = "$cleanArabic\n$cleanEnglish"
    this.text = SpannableString(combined).apply {
        setSpan(
            RelativeSizeSpan(scale),
            cleanArabic.length + 1,
            combined.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        setSpan(
            ForegroundColorSpan(englishColor),
            cleanArabic.length + 1,
            combined.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
    }
}