package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                Surface (modifier = Modifier.fillMaxSize()){
                    Cuadros()
                }

            }
        }
    }
}

@Composable
fun Completition(title: String,subtitle:String,modifier: Modifier = Modifier.padding(24.dp)) {
    val successIcon = painterResource(R.drawable.task_completed)
    Column (modifier = modifier.fillMaxSize(),verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Image(successIcon, contentDescription = null)
        Text(
            text = title,
            modifier = modifier.padding(top = 24.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = subtitle,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
    }
}
@Composable
fun Cuadros(){
    Column (Modifier.fillMaxWidth()){
        Row (Modifier.weight(1f)){
            Cuadrito(Color(0xFFEADDFF), "Titulo 1", "Desc 1",modifier = Modifier.weight(1f))//R.color.purple_clear
            Cuadrito(Color(0xFFD0BCFF), "Titulo 2", "Desc 1",modifier = Modifier.weight(1f))
        }
        Row (Modifier.weight(1f)){
            Cuadrito(Color(0xFFB69DF8), "Titulo 3", "Desc 1",modifier = Modifier.weight(1f))
            Cuadrito(Color(0xFFF6EDFF), "Titulo 4", "Desc 1",modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun Cuadrito(color: Color, titulo : String, descripcion : String,modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally


    ){//.padding(horizontal = 68.dp, vertical = 188.dp)
        Text(
            titulo,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        Text(descripcion)
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TaskManagerTheme {
       /* Completition(
            stringResource(R.string.completition_title),
            stringResource(R.string.completition_subtitle)
        )
       */
        Cuadros()

    }
}