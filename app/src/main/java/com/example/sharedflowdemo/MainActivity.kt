package com.example.sharedflowdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sharedflowdemo.ui.theme.SharedFlowDemoTheme
import kotlinx.coroutines.flow.SharedFlow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SharedFlowDemoTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Получаем ViewModel через viewModel()
                    val viewModel: DemoViewModel = viewModel()
                    ScreenSetup(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun ScreenSetup(
    modifier: Modifier = Modifier,
    viewModel: DemoViewModel = viewModel()
) {
    MainScreen(
        modifier = modifier,
        sharedFlow = viewModel.sharedFlow
    )
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    sharedFlow: SharedFlow<Int>
) {
    // Список для хранения получаемых значений
    val messages = remember { mutableStateListOf<Int>() }

    // Запускаем сбор данных при первой композиции
    LaunchedEffect(key1 = Unit) {
        sharedFlow.collect { value ->
            messages.add(value)
        }
    }

    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(messages) { item ->
            Text(
                text = "Collected Value = $item",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(5.dp)
            )
        }
    }
}

// Предпросмотр не работает с SharedFlow (LiveData/Flow не поддерживаются в Preview)
// Поэтому мы удаляем GreetingPreview или комментируем его.
// @Preview(showBackground = true)
// @Composable
// fun GreetingPreview() { ... }