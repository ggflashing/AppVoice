package com.example.appvoice.Presentation

import android.graphics.drawable.Drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.appvoice.R

@Preview
@Composable
fun HomeScreen (

    navController: NavHostController

) {

    Scaffold(containerColor = Color.White) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = Color.White, shape = RoundedCornerShape(1.dp))
                .padding(1.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(7.dp)
                    .background(
                        Color(0xFFA06FFD).copy(alpha = 0.1f),
                        shape = RoundedCornerShape(30.dp)
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(
                    modifier = Modifier
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)

                ) {

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(color = Color.Green, CircleShape)
                    )

                    Text(
                        fontSize = 14.sp,
                        text = "Vosk:активен"

                    )
                }


                Row(
                    modifier = Modifier
                        .padding(5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)

                ) {

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(color = Color.Green, CircleShape)
                    )
                    Text(
                        fontSize = 14.sp,
                        text = "TTS: готов"


                    )
                }

                Row(
                    modifier = Modifier
                        .padding(5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)

                ) {

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(color = Color.Gray, CircleShape)
                    )

                    Text(
                        fontSize = 14.sp,
                        text = "офлайн-режим"

                    )
                }
            }

            Spacer(modifier = Modifier.padding(top = 20.dp))


            Text(
                fontSize = 30.sp,
                text = "Главный экран",
                color = Color.Black
            )


            Spacer(modifier = Modifier.padding(top = 35.dp))

            Box(
                modifier = Modifier
                    .background(Color(0xFFA06FFD).copy(alpha = 0.1f), CircleShape)
                    .padding(35.dp),
            ) {

                Icon(
                    painter = painterResource(id = R.drawable.mic),
                    contentDescription = "mic",
                    modifier = Modifier.size(100.dp)
                        .padding(10.dp),
                    tint = Color.Unspecified
                )

            }

            Spacer(modifier = Modifier.padding(top = 20.dp))


            Text(

                text = buildAnnotatedString {
                    append("Примеры команд:\n")
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = Color(0xFFA06FFD).copy(alpha = 2f))) {
                        append("ВГВКМ · ВКРОР · ВКВГТ")
                    }
                },
                textAlign = TextAlign.Center,
            )

            Text(text = "или просто скажите «помощь»")

            Spacer(modifier = Modifier.padding(top = 5.dp))

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)

            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                Color(0xFFA06FFD).copy(alpha = 0.1f),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(20.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Основной",
                            textAlign = TextAlign.Center,
                        )

                        Text(
                            text = "42 команды",
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold

                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                Color(0xFFA06FFD).copy(alpha = 0.1f),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(20.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Префиксный",
                            textAlign = TextAlign.Center,
                        )

                        Text(
                            text = "18 шаблонов",
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold

                        )
                    }
                }
            }

             //   Spacer(modifier = Modifier.padding(top = 100.dp))
            Spacer(modifier = Modifier.weight(1f))

                Button(

                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    colors = ButtonDefaults.buttonColors(Color(0xD3673AB7)),
                    contentPadding = PaddingValues(16.dp),


                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.mic),
                            contentDescription = "mic",
                            modifier = Modifier.size(50.dp)
                                .padding(10.dp),
                            tint = Color.White
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(text = "Слушать", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 20.sp)
                    }


                }



                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),



                ) {

                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .padding(5.dp)
                            .background(Color.White, RoundedCornerShape(30.dp))
                            .border(1.dp, Color(0xFF1F1E1F).copy(alpha = 0.4f), RoundedCornerShape(30.dp)),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {

                        Icon(
                            painter = painterResource(id = R.drawable.upload),
                            contentDescription = "upload",
                            tint = Color(0xFFA06FFD).copy(alpha = 2f),
                            modifier = Modifier.size(45.dp)
                                .padding(end = 10.dp)
                        )

                        Text(
                            text = " Осн.\nJSON" ,
                            fontSize = 20.sp,
                            color = Color(0xFFA06FFD).copy(alpha = 2f)
                        )

                    }

                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .padding(5.dp)
                            .background(Color.White, RoundedCornerShape(30.dp))
                            .border(1.dp, Color(0xFF1F1E1F).copy(alpha = 0.4f), RoundedCornerShape(30.dp)),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.upload),
                            contentDescription = "upload",
                            tint = Color(0xFFA06FFD).copy(alpha = 2f),
                            modifier = Modifier.size(45.dp)
                                .padding(end = 10.dp)
                        )

                        Text(
                            text = "Преф.\nJSON",
                            fontSize = 20.sp,
                            color = Color(0xFFA06FFD).copy(alpha = 2f)
                        )

                    }

                }


        }
    }
}


