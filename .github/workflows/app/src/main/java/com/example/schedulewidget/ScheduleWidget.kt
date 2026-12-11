package com.example.schedulewidget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.*
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.*
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.background
import androidx.glance.color.ColorProvider
import java.util.Calendar

class ScheduleWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            WidgetContent()
        }
    }
}

class ScheduleWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ScheduleWidget()
}

@Composable
fun WidgetContent() {
    val dayOfWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
    
    val lessons = when (dayOfWeek) {
        Calendar.MONDAY -> listOf("1. Оф_молд. язык", "2. Математика", "3. География", "4. Русский язык")
        Calendar.TUESDAY -> listOf("1. Математика", "2. Англ. язык", "3. Физкультура", "4. История")
        Calendar.WEDNESDAY -> listOf("1. Русский язык", "2. Математика", "3. Литература", "4. ИЗО")
        Calendar.THURSDAY -> listOf("1. Математика", "2. Оф_молд. язык", "3. Математика", "4. Биология")
        Calendar.FRIDAY -> listOf("1. Литература", "2. Математика", "3. Русский язык", "4. История")
        else -> listOf("Уроков нет", "Отдыхай ✧")
    }
    
    val dayName = when (dayOfWeek) {
        Calendar.MONDAY -> "Понедельник"
        Calendar.TUESDAY -> "Вторник"
        Calendar.WEDNESDAY -> "Среда"
        Calendar.THURSDAY -> "Четверг"
        Calendar.FRIDAY -> "Пятница"
        else -> "Выходной"
    }

    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(Color(0xFF1A1A24))
            .padding(16.dp)
            .cornerRadius(24.dp)
    ) {
        Text(
            text = dayName,
            style = TextStyle(
                color = ColorProvider(Color(0xFF7C5CFF)),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier = GlanceModifier.height(8.dp))
        
        lessons.forEach { lesson ->
            Text(
                text = lesson,
                style = TextStyle(
                    color = ColorProvider(Color(0xFFE8E8F0)),
                    fontSize = 14.sp
                ),
                modifier = GlanceModifier.padding(vertical = 2.dp)
            )
        }
    }
}
