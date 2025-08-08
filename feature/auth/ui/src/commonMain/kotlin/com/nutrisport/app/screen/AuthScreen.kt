package com.nutrisport.app.screen

import ContentWithMessageBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextAlign
import com.logging.app.Log
import com.mmk.kmpauth.firebase.google.GoogleButtonUiContainerFirebase
import com.nutrisport.app.component.GoogleBtn
import com.nutrisport.app.shared.Alpha
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.SurfaceBrand
import com.nutrisport.app.shared.SurfaceError
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared.TextSecondary
import com.nutrisport.app.shared.TextWhite
import com.nutrisport.app.shared_resorce.BebasNueeFont
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import rememberMessageBarState

@Composable
fun AuthScreen(
    navigateToHome : () -> Unit
) {
    val viewModel : AuthViewModel = koinViewModel()
    val messageBarState = rememberMessageBarState()
    val scope = rememberCoroutineScope()
    var loadingState by remember { mutableStateOf(false) }

    Scaffold { padding ->
        ContentWithMessageBar(
            modifier = Modifier.padding(
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding(),
            ),
            messageBarState = messageBarState,
            errorMaxLines = 2,
            successContentColor = SurfaceBrand,
            successContainerColor = TextPrimary,
            errorContainerColor = SurfaceError,
            errorContentColor = TextWhite,


            ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "NUTRISPORT",
                        textAlign = TextAlign.Center,
                        fontFamily = BebasNueeFont(),
                        fontSize = FontSize.EXTRA_LARGE,
                        color = TextSecondary
                    )
                    Text(
                        modifier = Modifier.fillMaxWidth()
                            .alpha(Alpha.HALF),
                        text = "Sign in to Continue",
                        textAlign = TextAlign.Center,
                        fontSize = FontSize.EXTRA_REGULAR,
                        color = TextPrimary
                    )

                }
                GoogleButtonUiContainerFirebase(
                    linkAccount = false,
                    onResult = {result ->
                        result.onSuccess { user ->

                            Log.e("tag", "$user")
                            user?.let {user ->
                                viewModel.createUser(user){
                                    scope.launch {
                                        messageBarState.addSuccess("Authentication SuccessFull")
                                        delay(2000)
                                        navigateToHome()
                                    }

                                }

                            }

                            loadingState = false
                        }.onFailure { error ->
                            if(error.message?.contains("A network error") == true){
                                messageBarState.addError("Internet connection not available")
                            }else if(error.message?.contains("Idtoken is null") == true){
                                messageBarState.addError("Sign in Canceled")
                            }else{
                                messageBarState.addError(error.message ?: "Unknown problem")
                            }
                            loadingState = false
                        }
                    }
                ){
                    GoogleBtn(
                        loading = loadingState,
                        onClick = {
                            loadingState = true
                            this@GoogleButtonUiContainerFirebase.onClick()
                        }
                    )
                }
            }
        }
    }
}