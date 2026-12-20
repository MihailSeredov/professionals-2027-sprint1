package ru.mikhail.practice.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val pink = Color(0xFFD5285A)
private val rose = Color(0xFFF04370)
private val blush = Color(0xFFFFEDF2)
private val ink = Color(0xFF25212A)
private val pill = RoundedCornerShape(50)
private val roseGradient = Brush.linearGradient(listOf(Color(0xFFE43565), Color(0xFFC92150)))
private val colors = lightColorScheme(
    primary = pink, onPrimary = Color.White, secondary = rose,
    surface = Color.White, onSurface = ink, background = Color.White,
    onBackground = ink, surfaceVariant = blush, onSurfaceVariant = Color(0xFF625762),
    error = Color(0xFFB91C32)
)
private val type = Typography().let { it.copy(titleLarge = it.titleLarge.copy(fontSize = 22.sp)) }
private val space = 8.dp

/** Подключает общие цвета и типографику учебной библиотеки. */
@Composable
fun PracticeTheme(content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = colors, typography = type, content = content)

/** Кнопка с единым стилем и управляемой доступностью. */
@Composable
fun KitButton(label: String, onClick: () -> Unit, enabled: Boolean = true) =
    Button(onClick = onClick, enabled = enabled, shape = pill,
        colors = ButtonDefaults.buttonColors(disabledContainerColor = blush, disabledContentColor = Color(0xFF76646F))
    ) { Text(label) }

/** Чекбокс с подписью; состояние хранится на стороне вызывающего экрана. */
@Composable
fun KitCheckbox(label: String, checked: Boolean, onChange: (Boolean) -> Unit, enabled: Boolean = true) {
    Row(
        modifier = Modifier.fillMaxWidth().toggleable(checked, enabled = enabled, role = Role.Checkbox, onValueChange = onChange),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked, onCheckedChange = null, enabled = enabled)
        Text(label, modifier = Modifier.padding(start = space), color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (enabled) 1f else 0.38f))
    }
}

/** Поле ввода с обычным, ошибочным и отключённым состояниями. */
@Composable
fun KitField(label: String, value: String, onChange: (String) -> Unit, error: String? = null, enabled: Boolean = true) {
    TextField(
        value = value, onValueChange = onChange, label = { Text(label) },
        isError = error != null, enabled = enabled, singleLine = true,
        supportingText = if (error != null) ({ Text(error) }) else null,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent, errorContainerColor = Color.Transparent,
            unfocusedIndicatorColor = rose, focusedIndicatorColor = pink
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

/** Выбор значения из нижней панели. Открытие панели — состояние компонента. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KitSelect(title: String, selected: String, options: List<String>, onSelected: (String) -> Unit, enabled: Boolean = true) {
    var open by remember { mutableStateOf(false) }
    TextButton(onClick = { open = true }, enabled = enabled) {
        Text("$title: $selected  ▾")
    }
    if (open) ModalBottomSheet(onDismissRequest = { open = false }) {
        options.forEach { option ->
            TextButton(onClick = { onSelected(option); open = false }, modifier = Modifier.fillMaxWidth()) { Text(option) }
        }
        Spacer(Modifier.height(16.dp))
    }
}

/** Переключение между страницами; стрелки отключаются на границах. */
@Composable
fun KitPagination(page: Int, pages: Int, onPageChange: (Int) -> Unit) {
    require(pages > 0 && page in 1..pages)
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(space)) {
        KitButton("Назад", { onPageChange(page - 1) }, page > 1)
        Text("$page / $pages")
        KitButton("Далее", { onPageChange(page + 1) }, page < pages)
    }
}

/** Карточка с заголовком и кратким содержимым. */
@Composable
fun KitCard(title: String, body: String) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape).background(roseGradient).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(space)
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, color = Color.White)
        Text(body, color = Color.White)
    }
}

/** Навигационная панель с выбранным пунктом. */
@Composable
fun KitBottomBar(labels: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    NavigationBar(containerColor = pink, contentColor = Color.White, modifier = Modifier.clip(RoundedCornerShape(14.dp))) {
        labels.forEachIndexed { index, label ->
            NavigationBarItem(
                selected = selected == index, onClick = { onSelect(index) },
                icon = { Text(if (selected == index) "●" else "○") },
                label = { Text(label, maxLines = 1) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = pink, indicatorColor = Color.White,
                    unselectedIconColor = Color.White, selectedTextColor = Color.White,
                    unselectedTextColor = Color.White
                )
            )
        }
    }
}

/** Таймер отображает переданное число секунд и не запускает собственную задачу. */
@Composable
fun KitTimer(seconds: Int) {
    val safe = seconds.coerceAtLeast(0)
    val formatted = (safe / 60).toString().padStart(2, '0') + ":" + (safe % 60).toString().padStart(2, '0')
    Text(formatted, style = MaterialTheme.typography.headlineSmall)
}
