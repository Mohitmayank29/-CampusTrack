package com.example.manaclestudent

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.manaclestudent.R
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavController) {
    var studentId by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1565C0),  // Deep blue
            Color(0xFF42A5F5)   // Light blue
        )
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .imePadding()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {

                Image(
                    painter = painterResource(id =R.drawable.msell ), // replace with your logo
                    contentDescription = "School Logo",
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Welcome Back, Student!",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Sign in to access your dashboard",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(36.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {

                        OutlinedTextField(
                            value = studentId,
                            onValueChange = { studentId = it },
                            label = { Text("Student ID") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Student ID",
                                    tint = Color.Black
                                )
                            },
                            placeholder = { Text("Enter your school ID") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Blue,
                                unfocusedTextColor = Color.Blue,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedTrailingIconColor = Color.Black,
                                unfocusedTrailingIconColor = Color.Black,
                                focusedLabelColor = Color.Black,
                                focusedPlaceholderColor = Color.Gray,
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Gray,
                                cursorColor = Color.Black,
                                focusedPrefixColor = Color.Black,
                                unfocusedPrefixColor = Color.Black,
                                unfocusedLabelColor = Color.Black,


                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))


                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Password",
                                    tint = Color.Black

                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        painter = painterResource(
                                            id = if (passwordVisible)
                                                R.drawable.view_svg_icon
                                            else
                                                R.drawable.view_hide_svg_icon
                                        ),
                                        contentDescription = "Toggle password",
                                        tint = Color.Gray
                                    )
                                }
                            },
                            placeholder = { Text("Enter your password", color = Color.Gray) },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.Blue,
                                    unfocusedTextColor = Color.Blue,
                                   focusedContainerColor = Color.White,
                                   unfocusedContainerColor = Color.White,
                                  focusedTrailingIconColor = Color.Black,
                                 unfocusedTrailingIconColor = Color.Black,
                                focusedLabelColor = Color.Black,
                                focusedPlaceholderColor = Color.Gray,
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Gray,
                                cursorColor = Color.Black,
                                focusedPrefixColor = Color.Black,
                                unfocusedPrefixColor = Color.Black,
                                unfocusedLabelColor = Color.Black,




                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        TextButton(
                            onClick = {
                                navController.navigate(routes.teacherdashboard.route)
                                scope.launch {
                                    snackbarHostState.showSnackbar("Forgot password feature coming soon!")
                                }
                            },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Forgot Password?",color = Color.Blue)
                        }

                        Spacer(modifier = Modifier.height(16.dp))


                        Button(
                            onClick = {
                                if (studentId.isNotEmpty() && password.isNotEmpty()) {
                                    isLoading = true
                                    scope.launch {
                                        isLoading = false
                                        navController.navigate(routes.DashBoard2.route) {
                                            popUpTo("login") { inclusive = true }
                                        }
                                        snackbarHostState.showSnackbar("Welcome Student $studentId")

                                    }
                                } else {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Please fill in all fields")
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF1976D2)
                            )
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text(
                                    "Login",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Need help? Contact your school admin",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLogin() {
    LoginScreen(rememberNavController())
}
