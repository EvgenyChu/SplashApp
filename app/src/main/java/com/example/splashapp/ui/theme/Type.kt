package com.example.splashapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.splashapp.R

val fontBold = FontFamily(Font(R.font.nunito_extra_bold))
val fontRegular = FontFamily(Font(R.font.nunito_regular))
val fontMedium = FontFamily(Font(R.font.nunito_medium))

val Typography = Typography(
    bodyMedium = TextStyle(
        fontFamily = fontRegular,
        fontSize = 36.sp
    ),
    titleLarge = TextStyle(
        fontFamily = fontBold,
        fontSize = 48.sp
    ),
    titleMedium = TextStyle(
        fontFamily = fontBold,
        fontSize = 36.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)