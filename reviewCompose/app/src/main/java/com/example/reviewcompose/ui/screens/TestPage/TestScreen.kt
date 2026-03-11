package com.example.reviewcompose.ui.screens.TestPage

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewcompose.R


@Composable
fun TestScreen(
    onNavigateHome: () -> Unit
) {
    var currentPage by remember { mutableIntStateOf(0) }
    AnimatedContent(
        targetState = currentPage,
        transitionSpec = {
            fadeIn(tween(300)) togetherWith fadeOut(tween(300))
        },
        label = "test",
    ) { page ->
        when(page) {
            0 -> IntroTest(onStartClick = {
                currentPage = currentPage + 1
            })
            1 -> OpenTest(
                submitTest = {
                    currentPage = currentPage + 1
                }
            )
            2 -> Result(
                onHomeClick = {
                    onNavigateHome()
                }
            )
        }
    }
}

@Composable
fun IntroTest(
    onStartClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.ic_logo_psykids),
            contentDescription = null,
            modifier = Modifier
                .size(160.dp)
                .padding(bottom = 24.dp)
        )

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Bộ câu hỏi sàng lọc\nrối loạn phát triển",
                    color = Color(0xFFD8558A),
                    fontFamily = FontFamily(Font(R.font.afacadregular, FontWeight.Medium)),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 28.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Phát hiện rối loạn phát triển\nsớm cho trẻ theo từng độ tuổi",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.afacadregular, FontWeight.Medium)),
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Số câu hỏi: 20",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily(Font(R.font.afacadregular, FontWeight.Medium)),
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Thời lượng: 15 phút",
                        fontFamily = FontFamily(Font(R.font.afacadregular, FontWeight.Medium)),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onStartClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD8558A)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .height(56.dp)
                .width(180.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = "BẮT ĐẦU",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun OpenTest(
    submitTest: () -> Unit
) {
    val checkedStates = remember { mutableStateMapOf<Int, Boolean>() }
    val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDE4EE))
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                color = Color(0xFFD8558A),
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        ) {
                            append("Đối tượng: Bé abcd")
                        }
                    },
                    fontFamily = customFont
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = Color(0xFFD8558A), fontWeight = FontWeight.Bold, fontSize = 18.sp)) {
                            append("Độ tuổi: ")
                        }
                        withStyle(SpanStyle(color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 18.sp)) {
                            append("0 - 3 tháng tuổi")
                        }
                    },
                    fontFamily = customFont
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Đánh dấu vào ô bên phải nếu trẻ có\nnhững dấu hiệu sau:",
            fontFamily = customFont,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            LazyColumn(
                modifier = Modifier.padding(16.dp)
            ) {
                val questions = listOf(
                    "Trẻ có dấu hiệu \"Không bao giờ phát ra những âm thanh \"?",
                    "Trẻ có dấu hiệu \"Không biết thể hiện gì khi đói, ướt do đái, ị a\"?",
                    "Trẻ có dấu hiệu \"Không chớp mắt/ giật mình khi có tiếng động mạnh\"?",
                    "Trẻ có giảm vận động ở tay/ chân hoặc mềm nhẽo toàn thân không?",
                    "Trẻ có khóc nhiều, khó dỗ không?",
                    "Trẻ có bú kém hoặc khó nuốt không?",
                    "Trẻ có ít phản ứng với khuôn mặt của mẹ/người chăm sóc không?",
                    "Trẻ có vẻ quá mềm nhẽo hoặc quá cứng đơ không?"
                )

                itemsIndexed(questions) { index, question ->
                    val questionNumber = index + 1
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "$questionNumber. $question",
                            fontFamily = customFont,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black,
                            lineHeight = 22.sp,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 8.dp, top = 12.dp)
                        )

                        Checkbox(
                            checked = checkedStates[questionNumber] ?: false,
                            onCheckedChange = { isChecked ->
                                checkedStates[questionNumber] = isChecked
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = Color(0xFFD8558A),
                                checkmarkColor = Color.White,
                                uncheckedColor = Color.Gray
                            ),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    if (index < questions.size - 1) {
                        HorizontalDivider(
                            color = Color(0xFFEEEEEE),
                            thickness = 1.dp,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(
                        onClick = submitTest,
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD8558A)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                    ) {
                        Text(
                            text = "HOÀN THÀNH",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontFamily = customFont,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }
    }
}

@Composable
fun Result(
    onHomeClick: () -> Unit
) {
    val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))
    val darkPink = Color(0xFFD8558A)
    val warningRed = Color(0xFFE53935)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDE4EE))
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "KẾT QUẢ SÀNG LỌC",
                    color = darkPink,
                    fontSize = 18.sp,
                    fontFamily = customFont,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .border(width = 1.dp, color = warningRed, shape = RoundedCornerShape(50))
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "LẦN 1", color = warningRed, fontFamily = customFont, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Dấu hiệu: 1/20",
                    fontFamily = customFont,
                    fontStyle = FontStyle.Italic,
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Trẻ nghi ngờ có rối loạn phát triển !",
                    color = warningRed,
                    fontFamily = customFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Gia đình cần gửi trẻ đi khám\nbác sĩ Phục hồi chức năng Nhi.",
                    color = warningRed,
                    fontFamily = customFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // NÚT TRỞ VỀ TRANG CHỦ
        Button(
            onClick = onHomeClick,
            colors = ButtonDefaults.buttonColors(containerColor = darkPink),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .height(50.dp)
                .width(200.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = "Trở về trang chủ",
                color = Color.White,
                fontSize = 16.sp,
                fontFamily = customFont,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun test() {
    IntroTest (
        onStartClick = {}
    )
}