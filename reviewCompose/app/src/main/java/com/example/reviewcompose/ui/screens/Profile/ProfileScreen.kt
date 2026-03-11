package com.example.reviewcompose.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewcompose.R

@Composable
fun ProfileScreen() {
    // Khai báo màu và font
    val pinkBg = Color(0xFFFDE4EE)
    val darkPink = Color(0xFFD8558A)
    val warningRed = Color(0xFFE53935)
    val lightGrayBg = Color(0xFFFDF7FA)
    val dividerColor = Color(0xFFEEEEEE)
    val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(pinkBg)
                .padding(top = 16.dp, bottom = 32.dp)
        ) {
            // Nút Back và Tiêu đề
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { /* Xử lý back */ }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Back",
                        tint = darkPink,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Hồ sơ",
                    fontFamily = customFont,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(end = 40.dp)
                )

                Spacer(modifier = Modifier.weight(1f))
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(2.dp, Color.Black, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Avatar",
                        modifier = Modifier.size(60.dp),
                        tint = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Vũ Xuân Mai",
                    fontFamily = customFont,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Text(
                    text = "abcdxy11@gmail.com",
                    fontFamily = customFont,
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.Gray, CircleShape)
                        .background(Color.White)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "Con gái ABC",
                    fontFamily = customFont,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            val italicStyle = FontStyle.Italic
            val infoFontSize = 16.sp

            Text("Giới tính: Nữ", fontFamily = customFont, fontSize = infoFontSize, fontStyle = italicStyle)
            Spacer(modifier = Modifier.height(6.dp))

            Text("Tuổi: 2 tháng tuổi", fontFamily = customFont, fontSize = infoFontSize, fontStyle = italicStyle)
            Spacer(modifier = Modifier.height(6.dp))

            Text("Số lần sàng lọc: 2", fontFamily = customFont, fontSize = infoFontSize, fontStyle = italicStyle)
            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = buildAnnotatedString {
                    append("Số kết quả sàng lọc nghi ngờ: ")
                    withStyle(SpanStyle(color = warningRed)) {
                        append("1")
                    }
                },
                fontFamily = customFont,
                fontSize = infoFontSize,
                fontStyle = italicStyle
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(lightGrayBg)
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            Text(
                text = "Cài đặt",
                fontFamily = customFont,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Column(modifier = Modifier.fillMaxWidth()) {
            SettingItem(title = "Ngôn ngữ", icon = Icons.AutoMirrored.Filled.KeyboardArrowRight, iconTint = darkPink, customFont = customFont)
            HorizontalDivider(color = dividerColor, thickness = 1.dp)

            SettingItem(title = "Thông báo", icon = Icons.AutoMirrored.Filled.KeyboardArrowRight, iconTint = darkPink, customFont = customFont)
            HorizontalDivider(color = dividerColor, thickness = 1.dp)

            SettingItem(title = "Thanh toán", icon = Icons.AutoMirrored.Filled.KeyboardArrowRight, iconTint = darkPink, customFont = customFont)
            HorizontalDivider(color = dividerColor, thickness = 1.dp)

            SettingItem(title = "Đăng xuất", icon = Icons.AutoMirrored.Filled.ExitToApp, iconTint = Color.Gray, customFont = customFont)

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}


@Composable
fun SettingItem(
    title: String,
    icon: ImageVector,
    iconTint: Color,
    customFont: FontFamily
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Xử lý click */ }
            .padding(horizontal = 24.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontFamily = customFont,
            fontSize = 16.sp,
            color = Color.Black,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewProfileScreen() {
    ProfileScreen()
}