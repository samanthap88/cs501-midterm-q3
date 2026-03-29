package com.example.midterm_q3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.midterm_q3.ui.theme.Midtermq3Theme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentListScreen()
        }
    }
}

val students = listOf(
    "Alice","Bob","Charlie","Dana","Eric",
    "Fatima","Grace","Hiro","Isabel","Jack",
    "Karen","Luis","Maya","Nate","Olivia",
    "Priya","Quinn","Ravi","Sara","Tom"
)

@Composable
fun StudentListScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(students) { student ->
            StudentCard(name = student)
        }
    }
}

@Composable
fun StudentCard(name: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(16.dp),
        )
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Midtermq3Theme {
        Greeting("Android")
    }
}