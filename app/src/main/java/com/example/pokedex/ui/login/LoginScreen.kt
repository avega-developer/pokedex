package com.example.pokedex.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pokedex.R
import com.example.pokedex.ui.main.Routes

@Composable
fun LoginScreen(
    navController: NavController
) {
    val loginViewModel = hiltViewModel<LoginViewModel>()
    val viewState by loginViewModel.viewState.collectAsState()

    LaunchedEffect(viewState.navigateToScreen) {
        if (viewState.navigateToScreen.isNotEmpty()) {
            navController.navigate(viewState.navigateToScreen) {
                popUpTo(Routes.Login.route) { inclusive = true }
            }
        }
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFB3A125)),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(modifier = Modifier.padding(horizontal = 40.dp)) {
                LogoHeader()
                Spacer(modifier = Modifier.height(20.dp))
                EmailInput(loginViewModel = loginViewModel, viewState = viewState)
                Spacer(modifier = Modifier.height(10.dp))
                PasswordInput(loginViewModel = loginViewModel, viewState = viewState)
                Spacer(modifier = Modifier.height(10.dp))
                LoginButton(loginViewModel = loginViewModel, viewState = viewState)

            }
        }
    }
}

@Composable
private fun LogoHeader() {
    Image(
        painter = painterResource(id = R.drawable.pokelogo),
        contentDescription = null,
        Modifier.height(200.dp)
    )
}

@Composable
private fun EmailInput(loginViewModel: LoginViewModel, viewState: LoginState) {

    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        leadingIcon = {
            Icon(imageVector = Icons.Default.Person, contentDescription = null)
        },
        label = {
            Text(text = stringResource(id = R.string.email))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        value = viewState.email,
        onValueChange = {
            loginViewModel.setEmail(it)
        },
        isError = viewState.emailError != InputFieldError.Idle,
        trailingIcon = {
            if (viewState.emailError != InputFieldError.Idle)
                Icon(
                    imageVector = Icons.Filled.Error,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
        },
        supportingText = {
            if (viewState.emailError != InputFieldError.Idle)
                Text(text = stringResource(viewState.emailError.resource))
        }
    )
}

@Composable
private fun PasswordInput(loginViewModel: LoginViewModel, viewState: LoginState) {

    var passwordVisibility by remember { mutableStateOf(false) }

    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = viewState.password,
        onValueChange = {
            loginViewModel.setPassword(it)
        },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Lock, contentDescription = null)
        },
        label = {
            Text(text = stringResource(id = R.string.password))
        },
        trailingIcon = {
            val icon = if (passwordVisibility) {
                Icons.Rounded.VisibilityOff
            } else {
                Icons.Filled.Visibility
            }
            IconButton(
                onClick = { passwordVisibility = !passwordVisibility }
            ) {
                Icon(imageVector = icon, contentDescription = null)
            }
        },
        visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        isError = viewState.passwordError != InputFieldError.Idle,
        supportingText = {
            if (viewState.passwordError != InputFieldError.Idle)
                Text(
                    text = stringResource(viewState.passwordError.resource)
                )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF3B4CCA)
        )
    )
}

@Composable
private fun LoginButton(loginViewModel: LoginViewModel, viewState: LoginState) {
    Button(
        onClick = { loginViewModel.validateEmailAndPassword() },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFFF0000),
            contentColor = Color.White
        )

    ) {
        Text(stringResource(id = R.string.sign_in))
    }
}