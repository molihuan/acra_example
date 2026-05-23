package com.molihuan.acra_example

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.molihuan.acra_example.ui.theme.Acra_exampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Acra_exampleTheme {
                AppScreen()
            }
        }
    }

    companion object{
        fun go(context: Context){
            context.startActivity(Intent(context, MainActivity::class.java))
        }
    }
}

@Composable
fun AppScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    throw NullPointerException("测试空指针异常")
                }
            ) {
                Text(text = "点击崩溃")
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    Acra_exampleTheme {
        AppScreen()
    }
}