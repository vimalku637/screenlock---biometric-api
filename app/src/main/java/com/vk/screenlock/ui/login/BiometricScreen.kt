package com.vk.screenlock.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.vk.screenlock.ui.biometric.BiometricAuth
import com.vk.screenlock.utils.HelperClass.isBiometricAvailable

@Composable
fun BiometricScreen(
    onAuthenticated: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as FragmentActivity
    var errorMessage by remember { mutableStateOf("") }

    val biometricAuth = remember {
        BiometricAuth(
            activity = activity,
            onSuccess = {
                onAuthenticated()
            },
            onError = {
                errorMessage = it
            }
        )
    }

    LaunchedEffect(Unit) {
        if (isBiometricAvailable(context)) {
            biometricAuth.authenticate()
        } else {
            errorMessage = "Biometric not available"
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Secure Login", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            biometricAuth.authenticate()
        }) {
            Text("Unlock with Biometrics")
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        } else {
            CircularProgressIndicator()
        }
    }
}