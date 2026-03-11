package com.example.reviewcompose.ui.screens.register.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.reviewcompose.R
import com.example.reviewcompose.R.font.afacadregular
import com.example.reviewcompose.R.font.afacadbold
import com.example.reviewcompose.ui.nav.Destination
import org.koin.androidx.compose.koinViewModel

val BackGroundColor = Color(0xFFFFF7AD).copy(alpha = 0.3f)

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: RegisterViewModel = koinViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect{ destination ->
            navController.navigate(destination) {
                popUpTo<Destination.Register> {inclusive = true}
            }
        }
    }
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(viewModel.RegisterError) {
        viewModel.RegisterError?.let { errorMessage ->
            snackbarHostState.showSnackbar(
                message = errorMessage,
                duration = SnackbarDuration.Short
            )
            viewModel.RegisterError = null
        }
    }
    RegisterContent(
        snackbarHostState = snackbarHostState,
        email = viewModel.email,
        onEmailChange = {viewModel.email = it},
        gender = viewModel.gender,
        onGenderSelect = {viewModel.gender = it},
        birthYear =  viewModel.birthYear,
        onBirthChange = {viewModel.birthYear = it},
        password = viewModel.password,
        onPasswordChange = {viewModel.password = it},
        rePassword = viewModel.repassword,
        onRepasswordChange = {viewModel.repassword = it},
        Register = {
            viewModel.Register()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterContent(
    snackbarHostState: SnackbarHostState,
    email: String,
    onEmailChange: (String) -> Unit,
    gender: String,
    onGenderSelect: (String) -> Unit,
    birthYear : String,
    onBirthChange : (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    rePassword: String,
    onRepasswordChange: (String) -> Unit,
    Register: () -> Unit
) {

    Scaffold (
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Image(
                painter = ColorPainter(BackGroundColor),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
            )

            val focusManager = LocalFocusManager.current

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                       detectTapGestures(
                           onTap = {
                               focusManager.clearFocus()
                           }
                       )
                    },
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
                Spacer(modifier = Modifier.height(32.dp))
                Box(
                    modifier = Modifier
                        .size(width = 340.dp, height = 32.dp)
                ) {
                    Text(
                        text = "Tạo tài khoản mới",
                        fontFamily = FontFamily(
                            Font(
                                afacadbold, FontWeight.Bold
                            )
                        ),
                        color = Color(0xFFFE539E),
                        fontSize = 18.sp
                    )
                }
                OutlinedTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color(0xFFFFFFFF),
                        cursorColor = Color(0xFFE91E63),
                        focusedBorderColor = Color(0xFFE91E63),
                        unfocusedBorderColor = Color(0xFFFFFFFF)
                    ),
                    label = {
                        Text(
                            text = "Nhập email hoặc số điện thoại",
                            fontFamily = FontFamily(
                                Font(
                                    afacadregular, FontWeight.Medium
                                )
                            ),
                        )
                    },

                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .size(width = 340.dp, height = 64.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))


                Row(
                    modifier = Modifier.size(width = 340.dp, height = 64.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val options = listOf("Nam", "Nữ", "Khác")
                    var expanded by remember { mutableStateOf(false) }

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = gender,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Giới tính") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            shape = RoundedCornerShape(12.dp),
                            textStyle = TextStyle(
                                fontFamily = FontFamily(
                                    Font(
                                        afacadregular,
                                        FontWeight.Medium
                                    )
                                ),
                                fontSize = 16.sp
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color(0xFFFFFFFF),
                                cursorColor = Color(0xFFE91E63),
                                focusedBorderColor = Color(0xFFE91E63),
                                unfocusedBorderColor = Color(0xFFFFFFFF)
                            ),
                            modifier = Modifier
                                .menuAnchor()
                                .size(width = 150.dp, height = 64.dp)
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                        ) {
                            options.forEach { selectionOption ->
                                DropdownMenuItem(
                                    text = { Text(text = selectionOption, fontSize = 16.sp) },
                                    onClick = {
                                        onGenderSelect(selectionOption)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = birthYear,
                        onValueChange = onBirthChange,
                        label = {
                            Text(
                                text = "Năm sinh",
                                fontFamily = FontFamily(
                                    Font(
                                        afacadregular,
                                        FontWeight.Medium
                                    )
                                ),
                                fontSize = 16.sp
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color(0xFFFFFFFF),
                            cursorColor = Color(0xFFE91E63),
                            focusedBorderColor = Color(0xFFE91E63),
                            unfocusedBorderColor = Color(0xFFFFFFFF)
                        ),
                        modifier = Modifier.size(width = 170.dp, height = 64.dp)
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))

                OutlinedTextField(
                    value = rePassword,
                    onValueChange = onRepasswordChange,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color(0xFFFFFFFF),
                        cursorColor = Color(0xFFE91E63),
                        focusedBorderColor = Color(0xFFE91E63),
                        unfocusedBorderColor = Color(0xFFFFFFFF)
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    shape = RoundedCornerShape(12.dp),
                    label = {
                        Text(
                            text = "Xác nhận mật khẩu",
                            fontFamily = FontFamily(
                                Font(
                                    afacadregular,
                                    FontWeight.Medium
                                )
                            ),
                            fontSize = 16.sp
                        )
                    },

                    modifier = Modifier
                        .size(width = 340.dp, height = 64.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color(0xFFFFFFFF),
                        cursorColor = Color(0xFFE91E63),
                        focusedBorderColor = Color(0xFFE91E63),
                        unfocusedBorderColor = Color(0xFFFFFFFF)
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    shape = RoundedCornerShape(12.dp),
                    label = {
                        Text(
                            text = "Nhập mật khẩu",
                            fontFamily = FontFamily(
                                Font(
                                    afacadregular,
                                    FontWeight.Medium
                                )
                            ),
                            fontSize = 16.sp
                        )
                    },

                    modifier = Modifier
                        .size(width = 340.dp, height = 64.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = Register,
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
                        .size(width = 340.dp, height = 56.dp)
                ) {
                    Text(
                        text = "Đăng ký ngay",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                                FontWeight.Medium)
                        ),
                        fontSize = 16.sp,
                    )
                }
            }
        }
    }
}



//@Preview(showBackground = true)
//@Composable
//fun GetPreview() {
//    RegisterContent(
//        gender = "",
//        onEmailChange = {},
//        onGenderSelect = {},
//        onPasswordChange = {},
//        onRepasswordChange = {},
//        birthYear = "",
//        onBirthChange = {},
//        password = "",
//        rePassword = "",
//        Register = {}
//    );
//}