package com.example.pokedex.ui.login

import com.example.pokedex.R

data class LoginState(
    val navigateToScreen: String = "",
    val email: String = "",
    val emailError: InputFieldError = InputFieldError.Idle,
    val password: String = "",
    val passwordError: InputFieldError = InputFieldError.Idle,
)

sealed class InputFieldError(val resource: Int) {
    data object Idle : InputFieldError(resource = 0)
    data object RequiredField : InputFieldError(resource = R.string.required_field)
    data object InvalidEntry : InputFieldError(resource = R.string.invalid_entry)
}