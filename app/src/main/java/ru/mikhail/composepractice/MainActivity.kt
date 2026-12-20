package ru.mikhail.composepractice

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import ru.mikhail.practice.uikit.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        event("onCreate")
        setContent { PracticeTheme { StoryBook() } }
    }
    override fun onStart() { super.onStart(); event("onStart") }
    override fun onResume() { super.onResume(); event("onResume") }
    override fun onPause() { event("onPause"); super.onPause() }
    override fun onStop() { event("onStop"); super.onStop() }
    override fun onDestroy() { event("onDestroy"); super.onDestroy() }

    private fun event(name: String) { Log.i("StoryBook", "$name — MainActivity") }
}

@Composable
private fun StoryBook() {
    var checked by rememberSaveable { mutableStateOf(false) }
    var clicks by rememberSaveable { mutableIntStateOf(0) }
    var field by rememberSaveable { mutableStateOf("") }
    var selected by rememberSaveable { mutableStateOf("Не выбрано") }
    var page by rememberSaveable { mutableIntStateOf(1) }
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var seconds by rememberSaveable { mutableIntStateOf(20) }
    var running by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(running, seconds) {
        if (running && seconds > 0) { delay(1000); seconds--; if (seconds == 0) running = false }
    }
    Surface(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("StoryBook", style = MaterialTheme.typography.headlineMedium)
            Text("Кнопка: активная и недоступная")
            KitButton("Нажать ($clicks)", { clicks++; Log.i("StoryBook", "Кнопка — нажатие $clicks") })
            KitButton("Недоступная", {}, enabled = false)
            Text("Чекбокс: интерактивный и недоступные состояния")
            KitCheckbox("Переключить", checked, { checked = it })
            KitCheckbox("Не выбран", false, {}, enabled = false)
            KitCheckbox("Выбран", true, {}, enabled = false)
            KitField("Поле ввода", field, { field = it })
            KitField("С ошибкой", "", {}, error = "Заполните поле")
            KitField("Недоступно", "", {}, enabled = false)
            KitSelect("Выбор", selected, listOf("Один", "Два", "Три"), { selected = it })
            KitPagination(page, 3) { page = it }
            KitCard("Компонент карточки", "Заголовок и текст существуют независимо от экрана.")
            KitBottomBar(listOf("Главная", "Каталог", "Профиль"), tab) { tab = it }
            KitTimer(seconds)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton(if (running) "Пауза" else "Старт", { running = !running }, enabled = seconds > 0)
                KitButton("Сброс", { running = false; seconds = 20 })
            }
        }
    }
}
