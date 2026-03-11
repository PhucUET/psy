package com.example.reviewcompose.ui.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.reviewcompose.R
import com.example.reviewcompose.domain.usercase.RegisterStudentCase
import com.example.reviewcompose.ui.nav.Destination
import com.example.reviewcompose.ui.screens.register.profile.RegisterContent

import org.koin.androidx.compose.koinViewModel

val LightBackgroundColor = Color(0xFFF6F7F2)

@Composable
fun RegisterStudentScreen(
    navController: NavController,
    viewModel: RegisterChildViewModel = koinViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect { destination ->
            navController.navigate(destination) {
                popUpTo<Destination.RegisterStudent> {inclusive = true}
            }
        }
    }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(viewModel.addChildError) {
        viewModel.addChildError?.let { errorMessage ->
            snackbarHostState.showSnackbar(
                message = errorMessage,
                duration = SnackbarDuration.Short
            )
            viewModel.addChildError = null
        }
    }


    AddChildContent(
        snackbarHostState = snackbarHostState,
        fullName = viewModel.fullName,
        onFullNameChange = { viewModel.fullName = it },
        dob = viewModel.date_of_birth,
        onDobChange = { viewModel.date_of_birth = it },
        gender = viewModel.gender,
        onGenderChange = { viewModel.gender = it },
        pregnancyWeeks = viewModel.pregnancyWeeks,
        onPregnancyWeeksChange = { viewModel.pregnancyWeeks = it },
        isDiagnosed = viewModel.isDiagnosed,
        onDiagnosedChange = { viewModel.isDiagnosed = it },
        isScreened = viewModel.isScreened,
        onScreenedChange = { viewModel.isScreened = it },
        onCancelClick = { navController.popBackStack() },
        onRegisterClick = { viewModel.registerChild() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddChildContent(
    snackbarHostState: SnackbarHostState,
    fullName: String,
    onFullNameChange: (String) -> Unit,
    dob: String,
    onDobChange: (String) -> Unit,
    gender: String,
    onGenderChange: (String) -> Unit,
    pregnancyWeeks: String,
    onPregnancyWeeksChange: (String) -> Unit,
    isDiagnosed: String?,
    onDiagnosedChange: (String) -> Unit,
    isScreened: String?,
    onScreenedChange: (String) -> Unit,
    onCancelClick: () -> Unit,
    onRegisterClick: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(LightBackgroundColor)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { focusManager.clearFocus() })
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.ic_login),
                    contentDescription = "Logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(120.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Column(modifier = Modifier.width(340.dp)) {
                    Text(
                        text = "Đăng kí trẻ mới:",
                        color = Color(0xFFFE539E),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    CustomRequiredTextField(
                        value = fullName,
                        onValueChange = onFullNameChange,
                        label = "Họ tên"
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    CustomRequiredTextField(
                        value = dob,
                        onValueChange = onDobChange,
                        label = "Ngày sinh"
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    CustomRequiredTextField(
                        value = gender,
                        onValueChange = onGenderChange,
                        label = "Giới tính"
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    CustomRequiredTextField(
                        value = pregnancyWeeks,
                        onValueChange = onPregnancyWeeksChange,
                        label = "Trẻ được sinh vào tuần thứ mấy của thai kì?"
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    CheckboxQuestion(
                        question = "Trẻ đã từng được chẩn đoán tự kỷ/chậm phát triển trí tuệ/rối loạn phát triển chưa?",
                        selectedState = isDiagnosed,
                        onSelectionChange = onDiagnosedChange
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    CheckboxQuestion(
                        question = "Trẻ đã được sàng lọc trước đó bằng các bộ CDC/ASQ®-3/M-CHAT-R™ trên A365 chưa?",
                        selectedState = isScreened,
                        onSelectionChange = onScreenedChange
                    )

                    Spacer(modifier = Modifier.height(40.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(
                            onClick = onCancelClick,
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            modifier = Modifier.size(width = 140.dp, height = 48.dp)
                        ) {
                            Text("Hủy bỏ", color = Color.Black, fontSize = 16.sp)
                        }

                        Button(
                            onClick = onRegisterClick,
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF7AD)),
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            modifier = Modifier.size(width = 140.dp, height = 48.dp)
                        ) {
                            Text("Đăng kí", color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }
    }
}

@Composable
fun CustomRequiredTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(
                text = buildAnnotatedString {
                    append(label)
                    withStyle(SpanStyle(color = Color(0xFFE53935))) { append(" *") }
                },
                color = Color.Gray,
                fontSize = 14.sp
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            cursorColor = Color(0xFFFE539E),
            focusedBorderColor = Color.LightGray,
            unfocusedBorderColor = Color(0xFFE0E0E0)
        ),
        shape = RoundedCornerShape(8.dp),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun CheckboxQuestion(
    question: String,
    selectedState: String?,
    onSelectionChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                append(question)
                withStyle(SpanStyle(color = Color(0xFFE53935))) { append(" *") }
            },
            color = Color.Gray,
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedState == "false",
                    onCheckedChange = { onSelectionChange("false") },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFE539E))
                )
                Text("Chưa", fontSize = 15.sp)
            }
            Spacer(modifier = Modifier.width(40.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedState == "true",
                    onCheckedChange = { onSelectionChange("true") },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFE539E))
                )
                Text("Rồi", fontSize = 15.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun test() {
    AddChildContent(
        snackbarHostState = SnackbarHostState(),
        fullName = "Nguyễn Văn A",
        onFullNameChange = {},
        dob = "01/01/2024",
        onDobChange = {},
        gender = "Nam",
        onGenderChange = {},
        pregnancyWeeks = "38",
        onPregnancyWeeksChange = {},
        isDiagnosed = "false",
        onDiagnosedChange = {},
        isScreened = "true",
        onScreenedChange = {},
        onCancelClick = {},
        onRegisterClick = {}
    )
}