package com.mhdadev.vocabwidget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.color.ColorProvider
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.text.FontStyle
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

class SimpleWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            SimpleWidgetContent()
        }
    }
}

@Composable
fun SimpleWidgetContent() {
    val context = LocalContext.current
    val todayWord = WordStore.read(context)

    val textPrimary = ColorProvider(
        day = Color(0xFFFFFFFF),
        night = Color(0xFFFFFFFF)
    )
    val textSecondary = ColorProvider(
        day = Color(0xAAFFFFFF),
        night = Color(0xAAFFFFFF)
    )

    Box(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(Color(0xFF000000))
            .padding(14.dp)
    ) {
        // ── Layer 1: word content, centered ──
        Box(
            modifier = GlanceModifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "WORD OF THE DAY",
                    style = TextStyle(
                        color = textSecondary,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(GlanceModifier.height(6.dp))

                if (todayWord == null) {
                    Text(
                        text = "Open the app to load today's word",
                        style = TextStyle(color = textPrimary, fontSize = 13.sp)
                    )
                } else {
                    Text(
                        text = todayWord.word,
                        style = TextStyle(
                            color = textPrimary,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(GlanceModifier.height(3.dp))
                    Text(
                        text = "(${todayWord.partOfSpeech})",
                        style = TextStyle(
                            color = textSecondary,
                            fontSize = 11.sp,
                            fontStyle = FontStyle.Italic
                        )
                    )
                    Spacer(GlanceModifier.height(5.dp))
                    Text(
                        text = todayWord.definition,
                        style = TextStyle(
                            color = textSecondary,
                            fontSize = 12.sp
                        )
                    )
                }
            }
        }

        // ── Layer 2: logo, top-right, drawn on top ──
        Box(
            modifier = GlanceModifier.fillMaxSize(),
            contentAlignment = Alignment.TopEnd
        ) {
            Image(
                provider = ImageProvider(R.drawable.wynn_logo),
                contentDescription = null,
                modifier = GlanceModifier.size(20.dp)
            )
        }
    }
}