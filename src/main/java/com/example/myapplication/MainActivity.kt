package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Angel Yeschua Osorio Ruiz",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(
    name: String,
    modifier: Modifier = Modifier
) {

    val number = 2
    val course = "Advanced Android Programming"

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // 🔹 PRIMER RENGLÓN (ESCUDOS + EMPRESA)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = R.drawable.logofi),
                contentDescription = null,
                modifier = Modifier.size(50.dp, 50.dp)
            )

            Text(
                text = "Mecatronics Inc.",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Image(
                painter = painterResource(id = R.drawable.logounam),
                contentDescription = null,
                modifier = Modifier.size(50.dp, 50.dp)
            )
        }

        Spacer(modifier = Modifier.padding(12.dp))

        // 🔹 SEGUNDO RENGLÓN
        Text(
            text = "This certificate is presented to:",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.padding(16.dp))

        // 🔹 TERCER RENGLÓN (NOMBRE + FONDO)
        Box(
            contentAlignment = Alignment.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.andoid),
                contentDescription = null,
                alpha = 0.6f,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = name,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.padding(16.dp))

        // 🔹 CUARTO RENGLÓN
        Text(
            text = "has completed a $number hours course on",
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.padding(8.dp))

        // 🔹 QUINTO RENGLÓN
        Text(
            text = course,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.padding(40.dp))

        // 🔹 SEXTO RENGLÓN (FIRMAS)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                Image(
                    painter = painterResource(
                    id = R.drawable.firmatony
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(120.dp)
                )

                Text("Ing. Tony Stark")
                Text("CEO")
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(
                    id = R.drawable.firmabruce
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(120.dp)
                )

                Text("Dr. Bruce Wayne")
                Text("Director")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CertificatingCoursePreview() {
    MyApplicationTheme {
        CertificatingCourse("Angel Yeschua Osorio Ruiz")
    }
}