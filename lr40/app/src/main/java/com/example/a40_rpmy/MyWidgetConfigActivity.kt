package com.example.a40_rpmy

import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MyWidgetConfigActivity : ComponentActivity() {

    private var appWidgetId: Int = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Получаем ID виджета из Intent
        val intent = intent
        val extras = intent.extras
        if (extras != null) {
            appWidgetId = extras.getInt(
                AppWidgetManager.EXTRA_APPWIDGET_ID,
                AppWidgetManager.INVALID_APPWIDGET_ID
            )
        }

        // Если ID невалидный, закрываем активность с ошибкой
        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish()
            return
        }

        // Устанавливаем Compose UI
        setContent {
            MyWidgetConfigTheme { // Используйте свою тему или MaterialTheme3
                Surface(modifier = Modifier.fillMaxSize()) {
                    ConfigScreen(
                        onApplyClicked = { newText ->
                            // Действие при нажатии кнопки "Apply"
                            updateWidgetAndFinish(newText)
                        }
                    )
                }
            }
        }
    }

    private fun updateWidgetAndFinish(newText: String) {
        // 1. Обновляем виджет через AppWidgetManager
        val appWidgetManager = AppWidgetManager.getInstance(this)
        MyWidget.updateAppWidget(this, appWidgetManager, appWidgetId, newText)

        // 2. Готовим Intent с результатом (ID виджета)
        val resultValue = Intent().apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
        }

        // 3. Устанавливаем результат OK и закрываем активность
        setResult(RESULT_OK, resultValue)
        finish()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigScreen(onApplyClicked: (String) -> Unit) {
    var textFieldValue by remember { mutableStateOf("New Widget Text") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = textFieldValue,
            onValueChange = { textFieldValue = it },
            label = { Text("Widget Text") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { onApplyClicked(textFieldValue) }) {
            Text("Apply Text to Widget")
        }
    }
}

// Базовая тема, можно скопировать из MainActivity
@Composable
fun MyWidgetConfigTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        content = content
    )
}