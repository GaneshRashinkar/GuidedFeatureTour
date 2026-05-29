package com.ganeshrashinkar.guidedfeaturetour.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.ganeshrashinkar.guidedfeaturetour.R

val HostGroteskRegular = FontFamily(
    Font(R.font.host_grotesk_regular)
)

val HostGroteskMedium = FontFamily(
    Font(R.font.host_grotesk_medium)
)

val HostGroteskSemiBold = FontFamily(
    Font(R.font.host_grotesk_semibold)
)
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = HostGroteskRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 20.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = HostGroteskSemiBold,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 32.sp
    ),
    titleMedium = TextStyle(
        fontFamily = HostGroteskSemiBold,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 28.sp
    ),
    labelLarge = TextStyle(
        fontFamily = HostGroteskMedium,
        fontWeight = FontWeight.Medium,
        fontSize = 17.sp,
        lineHeight = 24.sp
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