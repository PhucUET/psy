package com.example.reviewcompose.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewcompose.R

val PinkBg = Color(0xFFFDE4EE)
val DarkPink = Color(0xFFD8558A)
val GrayPlaceholder = Color(0xFFD9D9D9)
val GrayLine = Color(0xFFE0E0E0)
val TextBlackBold = Color(0xFF222222)


data class TrainingCourseModel(
    val id: Int,
    val title: String,
    val location: String,
    val descriptionLines: Int = 4
)

val mockTrainingCourses = listOf(
    TrainingCourseModel(1, "KHÓA HƯỚNG DẪN\nCAN THIỆP TẠI NHÀ", "Hà Nội"),
    TrainingCourseModel(2, "KHÓA CAN THIỆP CÙNG\nCHUYÊN GIA", "TP. Hồ Chí Minh"),
    TrainingCourseModel(3, "KHÓA QUẢN LÝ CẢM\nXÚC CÁ NHÂN", "Học Online")
)
@Composable
fun ExamScreen() {
    var selectedCourse by remember { mutableStateOf<TrainingCourseModel?>(null) }

    AnimatedContent(
        targetState = selectedCourse != null,
        transitionSpec = { fadeIn(tween(300)) togetherWith fadeOut(tween(300)) },
        label = "training_course_flow",
    ) { isDetailScreen ->
        if (!isDetailScreen) {
            TrainingCourseListScreen(
                courses = mockTrainingCourses,
                onCardClick = { clickedCourse -> selectedCourse = clickedCourse }
            )
        } else {
            BackHandler { selectedCourse = null }
            selectedCourse?.let { course ->
                TrainingCourseDetailScreen(
                    course = course,
                    onBackClick = { selectedCourse = null }
                )
            }
        }
    }
}

@Composable
fun TrainingCourseListScreen(
    courses: List<TrainingCourseModel>,
    onCardClick: (TrainingCourseModel) -> Unit
) {
     val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PinkBg)
            .padding(top = 32.dp, start = 20.dp, end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "KHÓA HỌC",
             fontFamily = customFont,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextBlackBold,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            items(courses) { course ->
                TrainingCourseCard(
                    course = course,
                    onClick = { onCardClick(course) }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun TrainingCourseDetailScreen(
    course: TrainingCourseModel,
    onBackClick: () -> Unit
) {
    val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 8.dp)
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", modifier = Modifier.size(28.dp))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(GrayPlaceholder)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = course.title,
                // fontFamily = customFont,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextBlackBold,
                lineHeight = 28.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = Color.Gray, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Box(modifier = Modifier.width(100.dp).height(2.dp).background(GrayLine))
            }

            Spacer(modifier = Modifier.height(24.dp))

            repeat(course.descriptionLines) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(if (it == course.descriptionLines - 1) 0.6f else 0.9f)
                        .height(2.dp)
                        .background(GrayLine)
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { /* Xử lý đăng ký */ },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Text("Đăng kí", color = Color.White, fontWeight = FontWeight.Bold)
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    shadowElevation = 4.dp,
                    color = Color.White,
                    modifier = Modifier.weight(1f).height(48.dp).clickable {  }
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Text("Nhận tư vấn", color = DarkPink, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun TrainingCourseCard(
    course: TrainingCourseModel,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(108.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(GrayPlaceholder)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = course.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextBlackBold,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Box(modifier = Modifier.fillMaxWidth(0.8f).height(2.dp).background(GrayLine))
                Spacer(modifier = Modifier.height(6.dp))
                Box(modifier = Modifier.fillMaxWidth(0.6f).height(2.dp).background(GrayLine))

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = Color.Gray, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.fillMaxWidth().height(2.dp).background(GrayLine))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTrainingCourseFlow() {
    ExamScreen(

    )
}