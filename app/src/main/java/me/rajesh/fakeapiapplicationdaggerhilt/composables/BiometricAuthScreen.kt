package me.rajesh.fakeapiapplicationdaggerhilt.composables

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity


@Composable
fun BiometricAuthScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val activity = context.findActivity() as FragmentActivity
    var authResult by remember { mutableStateOf<String?>(null) }

    // ✅ Executor for BiometricPrompt
    val executor = ContextCompat.getMainExecutor(context)

    // ✅ Remember prompt instance
    val biometricPrompt = remember(activity) {
        if (activity != null) {
            BiometricPrompt(
                activity,
                executor,
                object : BiometricPrompt.AuthenticationCallback() {
                    override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                        super.onAuthenticationSucceeded(result)
                        authResult = "✅ Authentication successful"
                    }

                    override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                        super.onAuthenticationError(errorCode, errString)
                        authResult = "⚠️ Error: $errString"
                    }

                    override fun onAuthenticationFailed() {
                        super.onAuthenticationFailed()
                        authResult = "❌ Authentication failed"
                    }
                }
            )
        } else null
    }

    val promptInfo = remember {
        BiometricPrompt.PromptInfo.Builder()
            .setTitle("Biometric Login")
            .setSubtitle("Authenticate using fingerprint or face")
            .setDeviceCredentialAllowed(true)
            .build()
    }

    // ✅ UI
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Biometric Authentication", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            biometricPrompt?.authenticate(promptInfo)
        }) {
            Text("Start Authentication")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = authResult ?: "Waiting for authentication...",
            textAlign = TextAlign.Center
        )
    }
}

/**
 * ✅ Helper to get current Activity safely from any Compose LocalContext.
 */
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
