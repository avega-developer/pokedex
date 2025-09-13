package com.example.pokedex.ui.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import com.example.pokedex.ui.main.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
) : ViewModel() {

    private var _viewState = MutableStateFlow(LoginState())
    val viewState = _viewState.asStateFlow()

    fun setEmail(email: String) {
        _viewState.update { it.copy(email = email) }
        validateEmail()
    }

    private fun validateEmail() {
        if (_viewState.value.email.isEmpty())
            _viewState.update { it.copy(emailError = InputFieldError.RequiredField) }
        else {
            if (Patterns.EMAIL_ADDRESS.matcher(_viewState.value.email).matches())
                _viewState.update { it.copy(emailError = InputFieldError.Idle) }
            else
                _viewState.update { it.copy(emailError = InputFieldError.InvalidEntry) }
        }
    }

    fun setPassword(password: String) {
        _viewState.update { it.copy(password = password) }
        validatePassword()
    }

    private fun validatePassword() {
        if (_viewState.value.password.isEmpty())
            _viewState.update { it.copy(passwordError = InputFieldError.RequiredField) }
        else
            _viewState.update { it.copy(passwordError = InputFieldError.Idle) }
    }

    fun validateEmailAndPassword() {
        validateEmail()
        validatePassword()

        if (_viewState.value.emailError == InputFieldError.Idle && _viewState.value.passwordError == InputFieldError.Idle) {
            doLogin()
        }
    }

    private fun doLogin() {
        _viewState.update { it.copy(navigateToScreen = Routes.List.route) }
    }
}