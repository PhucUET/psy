package com.example.reviewcompose.ui.screens.login

import com.example.reviewcompose.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.sp
import com.example.reviewcompose.R.font.afacadregular
import com.example.reviewcompose.ui.nav.Destination
import org.koin.androidx.compose.koinViewModel
import androidx.navigation.NavController
val BackGroundColor = Color(0xFFFFF7AD).copy(alpha = 0.3f)

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = koinViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect { destination ->
            navController.navigate(destination) {
                if (destination is Destination.Main) {
                    popUpTo<Destination.Login> { inclusive = true }
                }
            }
        }
    }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel.loginError) {
        viewModel.loginError?.let { errorMessage ->
            snackbarHostState.showSnackbar(
                message =errorMessage,
                duration = SnackbarDuration.Short
            )
            viewModel.loginError = null
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ){ paddingValues ->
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
                    .fillMaxSize().pointerInput(Unit) {
                        detectTapGestures (onTap = {
                            focusManager.clearFocus()
                        })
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
                OutlinedTextField(
                    value = viewModel.email,
                    onValueChange = {viewModel.email = it},
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color(0xFFFFFFFF),
                        cursorColor = Color(0xFFE91E63),
                        focusedBorderColor = Color(0xFFE91E63),
                        unfocusedBorderColor = Color(0xFFFFFFFF)
                    ),
                    label = {Text(
                        text = "Nhập email hoặc số điện thoại",
                        fontFamily = FontFamily(Font(
                            afacadregular
                            , FontWeight.Normal)),
                        color = Color(0xFF828282),
                        fontSize = 16.sp
                    )},
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .size(width = 340.dp, height = 64.dp)
                )
                Spacer(modifier = Modifier.height(18.dp))
                OutlinedTextField(
                    value = viewModel.password,
                    onValueChange = {viewModel.password= it},
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color(0xFFFFFFFF),
                        cursorColor = Color(0xFFE91E63),
                        focusedBorderColor = Color(0xFFE91E63),
                        unfocusedBorderColor = Color(0xFFFFFFFF)
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    label = {Text(
                        text = "Nhập mật khẩu",
                        fontFamily = FontFamily(Font(
                            afacadregular
                            , FontWeight.Normal)),
                        color = Color(0xFF828282),
                        fontSize = 16.sp
                    )},
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .size(width = 340.dp, height = 64.dp)
                )
                Spacer(modifier = Modifier.height(36.dp))
                Row(
                    modifier = Modifier
                        .size(width = 340.dp, height = 32.dp),

                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                                .clickable { viewModel.checkBox = !viewModel.checkBox }
                    ) {
                        Checkbox(
                            checked = viewModel.checkBox,
                            onCheckedChange = {viewModel.checkBox = it},
                            colors = CheckboxDefaults.colors(
                                checkedColor = Color.Gray,
                                uncheckedColor = Color.Gray
                            )
                        )
                        Text(
                            text = "Lưu mật khẩu",
                            fontFamily = FontFamily(
                                Font(R.font.afacadmedium,
                                    FontWeight.Medium)
                            ),
                            color = Color.Gray,
                            fontSize = 16.sp,
                            modifier = Modifier
                                .align (Alignment.CenterVertically )
                        )
                    }
                        Text(
                            text = "Quên mật khẩu",
                            fontFamily = FontFamily(
                                Font(R.font.afacadmedium,
                                    FontWeight.Medium)
                            ),
                            color = Color(0xFFFF4848),
                            fontSize = 16.sp,
                            modifier = Modifier
                                .clickable {
                                    viewModel.onHehe()
                                }
                        )
                }
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = {viewModel.onLoginClick()},
                    contentPadding = PaddingValues(vertical = 0.dp),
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
                        text = "Đăng nhập ngay",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                             FontWeight.Medium)
                        ),
                        fontSize = 16.sp,
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .size(width = 340.dp, height = 32.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Chưa có tài khoản   ",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                                FontWeight.Medium)
                        ),
                        fontSize = 13.sp

                    )
                    Text(
                        "Đăng ký ngay",
                        fontFamily = FontFamily(
                            Font(R.font.afacadmedium,
                                FontWeight.Medium)
                        ),
                        color = Color(0xFFFF4848),
                        fontSize = 13.sp,
                        modifier = Modifier
                            .clickable{
                                viewModel.onRegisterClick()
                            }
                    )

                }
            }
        }
    }
}

