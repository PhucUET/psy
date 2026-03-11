package com.example.reviewcompose.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.reviewcompose.R

@Composable
fun firstMeet(
    doTestSangLoc: () -> Unit,
    toHome: () -> Unit
) {
    Scaffold { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Image(
                painter = painterResource(id = R.drawable.bg_watermark),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_login),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .padding(top = 75.dp)
                        .size(width = 105.dp, height = 131.dp)
                )
                Text(
                    text = "HOÀN THÀNH",
                    color = Color(0xFFFE539E),
                    fontFamily = FontFamily(Font(
                        resId = R.font.afacadbold,
                        weight = FontWeight.Bold
                    )),
                    fontSize = 48.sp
                )
                Spacer(modifier = Modifier.height(48.dp))
                Text(
                    text = "Cha/Mẹ đã cho con làm bài kiểm ",
                    color = Color(0xFFFE539E),
                    fontFamily = FontFamily(Font(
                        resId = R.font.afacadregular,
                        weight = FontWeight.Medium
                    )),
                    fontSize = 25.sp
                )
                Text(
                    text = "tra sàng lọc chưa ?",
                    color = Color(0xFFFE539E),
                    fontFamily = FontFamily(Font(
                        resId = R.font.afacadregular,
                        weight = FontWeight.Medium
                    )),
                    fontSize = 25.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = doTestSangLoc,
                    colors = ButtonDefaults.buttonColors(
                        Color(0xFFFE539E)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp,
                        pressedElevation = 4.dp,
                        disabledElevation = 0.dp
                    ),
                    modifier = Modifier
                        .size(width = 280.dp, height = 56.dp)
                        .padding(0.dp)
                ) {
                    Text(
                        text = "Chưa, làm miễn phí ngay",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                                FontWeight.Medium)
                        ),
                        fontSize = 22.sp,
                        modifier = Modifier.padding(0.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = toHome,
                    colors = ButtonDefaults.buttonColors(
                        Color(0xFFFE539E)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp,
                        pressedElevation = 4.dp,
                        disabledElevation = 0.dp
                    ),
                    modifier = Modifier
                        .size(width = 280.dp, height = 56.dp)
                        .padding(0.dp)
                ) {
                    Text(
                        text = "Đã làm rồi",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                                FontWeight.Medium)
                        ),
                        fontSize = 22.sp,
                        modifier = Modifier.padding(0.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = toHome,
                    colors = ButtonDefaults.buttonColors(
                        Color(0xFFFE539E)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp,
                        pressedElevation = 4.dp,
                        disabledElevation = 0.dp
                    ),
                    modifier = Modifier
                        .size(width = 280.dp, height = 56.dp)
                        .padding(0.dp)
                ) {
                    Text(
                        text = "Chưa làm, bỏ qua",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                                FontWeight.Medium)
                        ),
                        fontSize = 22.sp,
                        modifier = Modifier.padding(0.dp)
                    )
                }
            }
        }
    }
}
