package com.toudo.feature.auth.presentation.frontdoor

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.toudo.feature.auth.R
import com.toudo.core.ui.theme.ToudoTheme
import com.toudo.core.utils.validateIfTextQualifiesEmailPattern
import kotlinx.coroutines.flow.collectLatest

@Composable
fun FrontDoorScreen(
    viewModel: FrontDoorViewModel = hiltViewModel(),
    onNavigateToSignUpScreen: () -> Unit/*,
    onNavigateToDashboard: () -> Unit*/
) {
    val frontDoorUiState = viewModel.frontDoorUIState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val lifecycleOwner = LocalLifecycleOwner.current

    FrontDoorContent(
        state = frontDoorUiState.value,
        onIntent = { viewModel.handleIntent(it) }
    )

    LaunchedEffect(viewModel.frontDoorEvent, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.frontDoorEvent.collectLatest { event ->
                when(event) {
                    is FrontDoorEvent.NavigateToSignUpScreen    ->  onNavigateToSignUpScreen()
                    is FrontDoorEvent.ShowSnackBar              ->  snackbarHostState.showSnackbar(event.msg)

                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FrontDoorScreenPreview() {
    ToudoTheme(dynamicTheme = false) {
        FrontDoorContent(
            state = FrontDoorUIState.Standing,
            onIntent = {}
        )
    }
}

@Composable
fun FrontDoorContent(
    state: FrontDoorUIState,
    onIntent: (FrontDoorIntent) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var isEmailValid by remember { mutableStateOf(true) }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // app logo
            Image(
                painter = painterResource(com.toudo.core.ui.R.drawable.toudo_logo),
                contentDescription = stringResource(R.string.label_front_door_fragment_logo),
                modifier = Modifier
                    .size(200.dp)
                    .padding(bottom = 16.dp)
            )

            // app Title
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 64.dp)
            )

            // email input field (textInputLayout style)
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    if(it.isNotBlank()) {
                        isEmailValid = it.validateIfTextQualifiesEmailPattern()
                    } else {
                        isEmailValid = true
                    }
                },
                label = { Text(stringResource(R.string.email_hint)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                isError = !isEmailValid,
                supportingText = {
                    if(!isEmailValid) {
                        Text(stringResource(R.string.invalid_email_format), color = MaterialTheme.colorScheme.error)
                    }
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
            )

            // password input field (textInputLayout style)
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(stringResource(R.string.password_hint)) },
                singleLine = true,
                visualTransformation = if(isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val icon = if(isPasswordVisible)
                        com.toudo.core.ui.R.drawable.ic_outlined_visibility_24
                    else
                        com.toudo.core.ui.R.drawable.ic_outlined_visibility_off_24
                    val description = if(isPasswordVisible) stringResource(R.string.hide_password) else stringResource(R.string.show_password)
                    IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                        Icon(
                            painter = painterResource(icon),
                            contentDescription = description.toString()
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
                    .padding(bottom = 24.dp)
            )

            // login button
            Button(
                onClick = { onIntent(FrontDoorIntent.Login(email, password)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
                    .height(50.dp)
            ) {
                Text(
                    text = stringResource(R.string.log_in),
                    style = MaterialTheme.typography.titleMedium
                )
            }

            // sign up screen text
            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.sign_up_message))
                    withLink(
                        link = LinkAnnotation.Clickable(
                            tag = "clickable_tag",
                            styles = TextLinkStyles(
                                style = SpanStyle(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            ),
                            linkInteractionListener = {
                                onIntent(FrontDoorIntent.NavigateToSignUpScreen)
                            }
                        )
                    ) {
                        append("Here")
                    }
                }
            )
        }
    }
}