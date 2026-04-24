package com.example.hngexpensetracker.components


import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.example.hngexpensetracker.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val fontName = GoogleFont(" Manrope ")
val fontName2 = GoogleFont(" Inter ")

val fontFamily1 = FontFamily(
    Font(
        googleFont = fontName,
        fontProvider = provider,
        weight = FontWeight.ExtraBold
    )
)

val boldfontFamily1 = FontFamily(
    Font(
        googleFont = fontName,
        fontProvider = provider,
        weight = FontWeight.Bold
    )
)

val fontFamily2 = FontFamily(
    Font(
        googleFont = fontName2,
        fontProvider = provider,
        weight = FontWeight.Bold,
    )
)

val regularfontFamily2 = FontFamily(
    Font(
        googleFont = fontName2,
        fontProvider = provider,
        //weight = FontWeight.Regular,
    )
)

val italicfontFamily2 = FontFamily(
    Font(
        googleFont = fontName2,
        fontProvider = provider,
        //weight = FontWeight.Bold,
        style = FontStyle.Italic
    )
)