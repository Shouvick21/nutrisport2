package com.nutrisport.chheckout.paymentCompleted

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nutrisport.app.shared.Surface
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.component.InfoCard
import com.nutrisport2.component.PrimaryButton
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PaymentCompletedScreen(
    navigateBack: () -> Unit,
) {
    val viewModel = koinViewModel<PaymentViewModel>()
//    val screenState = viewModel.screenState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Surface)
            .systemBarsPadding()
            .padding(all = 24.dp)
    ) {
        Column {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center
            ) {
                InfoCard(
                    title = "Success!",
                    subtitle = "Your purchase is on the way.",
                    image = Resources.Image.checkmarkImage
                )
            }
            PrimaryButton(
                text = "Go back",
                icon = Resources.Icon.RightArrow,
                onClick = navigateBack
            )
        }
//        screenState.DisplayResult(
//            onLoading = { LoadingCard(modifier = Modifier.fillMaxSize()) },
//            onSuccess = {
//                Column {
//                    Box(
//                        modifier = Modifier.weight(1f),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        InfoCard(
//                            title = "Success!",
//                            subtitle = "Your purchase is on the way.",
//                            image = Resources.Image.checkmarkImage
//                        )
//                    }
//                    PrimaryButton(
//                        text = "Go back",
//                        icon = Resources.Icon.RightArrow,
//                        onClick = navigateBack
//                    )
//                }
//            },
//            onError = { message ->
//                Column {
//                    Box(
//                        modifier = Modifier.weight(1f),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        InfoCard(
//                            title = "Oops!",
//                            subtitle = message,
//                            image = Resources.Image.cat
//                        )
//                    }
//                    PrimaryButton(
//                        text = "Go back",
//                        icon = Resources.Icon.RightArrow,
//                        onClick = navigateBack
//                    )
//                }
//            }
//        )
    }
}