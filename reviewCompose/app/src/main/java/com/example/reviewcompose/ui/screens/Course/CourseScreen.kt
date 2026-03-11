package com.example.reviewcompose.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewcompose.R // Đảm bảo import R của project

// ==========================================
// 1. CÁC BIẾN MÀU SẮC DÙNG CHUNG
// ==========================================
val LightPinkBackground = Color(0xFFF6DDF0)
val TextBlack = Color(0xFF000000)
val TextGray = Color(0xFF666666)
val darkPink = Color(0xFFD8558A)

data class ExerciseModel(
    val id: Int,
    val title: String,
    val dueDate: String,
    val imageRes: Int,
    val lessons: List<String>
) {
    val exerciseCount: Int get() = lessons.size
}

val mockExercises = listOf(
    ExerciseModel(
        id = 1,
        title = "Bài tập Thực hành",
        dueDate = "30/01/2026",
        imageRes = R.drawable.ic_profile, // Nhớ đổi thành ảnh thật của bạn
        lessons = listOf("Bài 1: Hồi đáp", "Bài 2: Giao tiếp mắt", "Bài 3: Bắt chước", "Bài 4: Hít thở", "Bài 5: Kể chuyện")
    ),
    ExerciseModel(
        id = 2,
        title = "Bài tập Ngôn ngữ",
        dueDate = "05/02/2026",
        imageRes = R.drawable.ic_profile,
        lessons = listOf("Bài 1: Luyện phát âm 'A', 'O'", "Bài 2: Gọi tên đồ vật quen thuộc", "Bài 3: Ghép từ đơn giản")
    ),
    ExerciseModel(
        id = 3,
        title = "Bài tập Vận động",
        dueDate = "10/02/2026",
        imageRes = R.drawable.ic_profile,
        lessons = listOf("Bài 1: Cầm nắm đồ vật", "Bài 2: Giữ thăng bằng", "Bài 3: Nhảy lò cò", "Bài 4: Lăn bóng")
    )
)

@Composable
fun CourseScreen() {
    var selectedExercise by remember { mutableStateOf<ExerciseModel?>(null) }

    AnimatedContent(
        targetState = selectedExercise != null,
        transitionSpec = {
            fadeIn(tween(300)) togetherWith fadeOut(tween(300))
        },
        label = "course_flow",
    ) { isDetailScreen ->
        if (!isDetailScreen) {
            InterventionMain(
                exercises = mockExercises,
                onCardClick = { clickedExercise -> selectedExercise = clickedExercise }
            )
        } else {
            BackHandler { selectedExercise = null }
            selectedExercise?.let { exercise ->
                CourseDetail(
                    currentExercise = exercise,
                    onBackClick = { selectedExercise = null }
                )
            }
        }
    }
}

@Composable
fun InterventionMain(
    exercises: List<ExerciseModel>,
    onCardClick: (ExerciseModel) -> Unit
) {
    val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(top = 32.dp, start = 20.dp, end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "BÀI TẬP CAN THIỆP",
            fontFamily = customFont,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextBlack,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(modifier = Modifier.weight(1f), title = "Bài tập đã làm", value = "0", fontFamily = customFont)
            StatCard(modifier = Modifier.weight(1f), title = "Điểm trung bình", value = "0", fontFamily = customFont)
        }

        Spacer(modifier = Modifier.height(40.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            items(exercises) { exercise ->
                ExerciseCard(
                    title = exercise.title,
                    exerciseCount = exercise.exerciseCount,
                    dueDate = exercise.dueDate,
                    imageRes = exercise.imageRes,
                    fontFamily = customFont,
                    onClick = { onCardClick(exercise) }
                )
            }
        }
    }
}

@Composable
fun CourseDetail(
    currentExercise: ExerciseModel,
    onBackClick: () -> Unit
) {
    val customFont = FontFamily(Font(R.font.afacadregular, FontWeight.Medium))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(top = 24.dp, start = 20.dp, end = 20.dp)
    ) {
        Text(
            text = currentExercise.title,
            fontFamily = customFont,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = darkPink,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding  = PaddingValues(bottom = 32.dp)
        ) {
            items(currentExercise.lessons) { lessonName ->
                CourseCardItem(title = lessonName, fontFamily = customFont)
            }

        }
    }
}

@Composable
fun StatCard(modifier: Modifier = Modifier, title: String, value: String, fontFamily: FontFamily) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LightPinkBackground),
        modifier = modifier.height(110.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(title, fontFamily = fontFamily, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextBlack)
            Spacer(modifier = Modifier.height(12.dp))
            Text(value, fontFamily = fontFamily, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextBlack)
        }
    }
}

@Composable
fun ExerciseCard(title: String, exerciseCount: Int, dueDate: String, imageRes: Int, fontFamily: FontFamily, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(76.dp).clip(RoundedCornerShape(12.dp)).border(1.dp, Color(0xFFEEEEEE), RoundedCornerShape(12.dp)).background(Color(0xFFFFF7AD))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
                Text(title, fontFamily = fontFamily, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = TextBlack)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Số bài: $exerciseCount", fontFamily = fontFamily, fontSize = 14.sp, fontStyle = FontStyle.Italic, color = TextGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text("Đến hạn: $dueDate", fontFamily = fontFamily, fontSize = 14.sp, fontStyle = FontStyle.Italic, color = TextGray)
            }
        }
    }
}

@Composable
fun CourseCardItem(title: String, fontFamily: FontFamily) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDE4EE)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth().height(80.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(52.dp).clip(RoundedCornerShape(12.dp)).background(darkPink),
                contentAlignment = Alignment.Center
            ) {
                Icon(painter = painterResource(id = R.drawable.ic_profile), contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, fontFamily = fontFamily, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = darkPink)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCourseScreen() {
    CourseScreen()
}