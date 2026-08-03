package com.toudo.feature.auth.presentation.signup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.Sex
import com.toudo.core.domain.model.UserType
import com.toudo.core.ui.R.*
import com.toudo.core.ui.composable.ToudoOutlinedDropDownMenu
import com.toudo.core.ui.theme.ToudoTheme
import com.toudo.core.utils.validateIfTextQualifiesEmailPattern
import com.toudo.feature.auth.R
import kotlinx.coroutines.flow.collectLatest

/**
 * temporary screen for now. should revisit and make this look nicer.
 *
 * potential screen: keep all elements but add the logo from the frontdoor screen but make
 * its opacity 50% and slide in elements from the left of the screen to position in the center
 */
@Composable
fun SignUpScreen(
    viewModel: SignUpViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val signUpState = viewModel.signUpUIState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    val snackbarHostState = remember { SnackbarHostState() }

    SignUpContent(
        state = signUpState.value,
        onIntent = { viewModel.handleIntent(it) }
    )

    LaunchedEffect(viewModel.signUpEvent, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.signUpEvent.collectLatest { event ->
                when(event) {
                    is SignUpEvent.ShowSnackBar ->  snackbarHostState.showSnackbar(event.msg)
                    is SignUpEvent.NavigateToFrontDoor  ->  onNavigateBack()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview() {
    ToudoTheme(dynamicTheme = false) {
        SignUpContent(
            state = SignUpUIState.Standing,
            onIntent = {}
        )
    }
}

@Composable
fun SignUpContent(
    state: SignUpUIState,
    onIntent: (SignUpIntent) -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var dateOfBirth by remember { mutableStateOf("") }
    var userType by remember { mutableStateOf(UserType.CUSTOMER) }
    var sex by remember { mutableStateOf(Sex.MALE) }
    var email by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isEmailValid by remember { mutableStateOf(false) }
    var isPasswordVisible by remember { mutableStateOf(false) }
    val isButtonEnabled = remember(state, isEmailValid) {
        state is SignUpUIState.FormCompletion
                && state.isComplete
                && isEmailValid
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.sign_up_header),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                // usertype drop down menu
                ToudoOutlinedDropDownMenu(
                    listItems = UserType.entries.map { it.name.lowercase() },
                    label = stringResource(R.string.user_type_hint),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    onOptionSelected = {
                        userType = UserType.fromValue(it)
                        onIntent(
                            SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_USER_TYPE, it)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_person_primary),
                            contentDescription = stringResource(R.string.user_type_hint)
                        )
                    }
                )
                // sex drop down menu
                ToudoOutlinedDropDownMenu(
                    listItems = Sex.entries.map { it.name.lowercase() },
                    label = stringResource(R.string.sex_hint),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    onOptionSelected = {
                        sex = Sex.fromValue(it)
                        onIntent(
                            SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_SEX, it)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_person_primary),
                            contentDescription = stringResource(R.string.sex_hint)
                        )
                    }
                )

                // first name input field (textInputLayout style)
                OutlinedTextField(
                    value = firstName,
                    onValueChange = {
                        firstName = it
                        onIntent(SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_FIRST_NAME, it))
                    },
                    label = { Text(stringResource(R.string.first_name_hint)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_person_primary),
                            contentDescription = stringResource(R.string.first_name_hint)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Black,
                        focusedTextColor = MaterialTheme.colorScheme.primary,
                        unfocusedTextColor = Color.Black,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        errorTextColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // last name input field (textInputLayout style)
                OutlinedTextField(
                    value = lastName,
                    onValueChange = { lastName = it
                        onIntent(SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_LAST_NAME, it))
                    },
                    label = { Text(stringResource(R.string.last_name_hint)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_person_primary),
                            contentDescription = stringResource(R.string.last_name_hint)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Black,
                        focusedTextColor = MaterialTheme.colorScheme.primary,
                        unfocusedTextColor = Color.Black,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        errorTextColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // date of birth input field (textInputLayout style)
                OutlinedTextField(
                    value = dateOfBirth,
                    onValueChange = { dateOfBirth = it
                        onIntent(SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_DATE_OF_BIRTH, it))
                    },
                    label = { Text(stringResource(R.string.date_of_birth_hint)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_calendar_primary),
                            contentDescription = stringResource(R.string.date_of_birth_hint)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Black,
                        focusedTextColor = MaterialTheme.colorScheme.primary,
                        unfocusedTextColor = Color.Black,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        errorTextColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // phone number input field (textInputLayout style)
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it
                        onIntent(SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_PHONE_NUMBER, it))
                    },
                    label = { Text(stringResource(R.string.phone_number_hint)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_phone_primary),
                            contentDescription = stringResource(R.string.phone_number_hint)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Black,
                        focusedTextColor = MaterialTheme.colorScheme.primary,
                        unfocusedTextColor = Color.Black,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        errorTextColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // email input field (textInputLayout style)
                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        isEmailValid = it.validateIfTextQualifiesEmailPattern()
                        if(isEmailValid) {
                            onIntent(SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_EMAIL, it))
                        }
                    },
                    label = { Text(stringResource(R.string.email_hint)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = !isEmailValid,
                    supportingText = if(!isEmailValid) {
                        { Text(stringResource(R.string.invalid_email_format), color = MaterialTheme.colorScheme.error) }
                    } else {
                        null
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_email_primary),
                            contentDescription = stringResource(R.string.email_hint)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Black,
                        focusedTextColor = MaterialTheme.colorScheme.primary,
                        unfocusedTextColor = Color.Black,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        errorTextColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // password input field (textInputLayout style)
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it
                        onIntent(SignUpIntent.UpdateUserSignUpMap(BackendConstants.BASE_USER_NAKED_PASS, it))
                    },
                    label = { Text(stringResource(R.string.password_hint)) },
                    singleLine = true,
                    visualTransformation = if(isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(drawable.ic_password_primary),
                            contentDescription = stringResource(R.string.password_hint)
                        )
                    },
                    trailingIcon = {
                        val icon = if(isPasswordVisible)
                            drawable.ic_outlined_visibility_24
                        else
                            drawable.ic_outlined_visibility_off_24
                        val description = if(isPasswordVisible)
                            stringResource(R.string.hide_password)
                        else
                            stringResource(R.string.show_password)
                        IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                            Icon(
                                painter = painterResource(icon),
                                contentDescription = description
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Black,
                        focusedTextColor = MaterialTheme.colorScheme.primary,
                        unfocusedTextColor = Color.Black,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        errorTextColor = Color.Red
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )

                // Create Account Button
                // login button
                Button(
                    onClick = { onIntent(SignUpIntent.SignUp) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .height(50.dp),
                    enabled = isButtonEnabled
                ) {
                    Text(
                        text = stringResource(R.string.create_account),
                        style = MaterialTheme.typography.titleMedium
                    )
                }

            }
        }
    }

}