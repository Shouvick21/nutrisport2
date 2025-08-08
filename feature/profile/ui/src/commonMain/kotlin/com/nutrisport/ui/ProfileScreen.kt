package com.nutrisport.ui

import ContentWithMessageBar
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.logging.app.Log
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.IconPrimary
import com.nutrisport.app.shared.Surface
import com.nutrisport.app.shared.SurfaceBrand
import com.nutrisport.app.shared.SurfaceError
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared.TextWhite
import com.nutrisport.app.shared.domain.Country
import com.nutrisport.app.shared_resorce.BebasNueeFont
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.component.PrimaryButton
import com.nutrisport2.component.ProfileForm
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import rememberMessageBarState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navigateBack: () -> Unit
) {
    var country by remember {
        mutableStateOf(Country.Serbia)
    }
    val viewModel = koinViewModel<ProfileViewModel>()
    val screenState by viewModel.screenState.collectAsState()
    val apiState = viewModel.apiState.collectAsState()
    val isFormValid by viewModel.isFormValid.collectAsState()
    val messageBarState = rememberMessageBarState()

    Scaffold(
        containerColor = Surface,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Profile",
                        fontFamily = BebasNueeFont(),
                        fontSize = FontSize.LARGE,
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = navigateBack
                    ) {
                        Icon(
                            painter = painterResource(Resources.Icon.BackArrow),
                            contentDescription = "close icon",
                            tint = IconPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Surface,
                    scrolledContainerColor = Surface,
                    navigationIconContentColor = IconPrimary,
                    titleContentColor = TextPrimary,
                    actionIconContentColor = IconPrimary
                )
            )
        }
    ) { padding ->
        ContentWithMessageBar(
            contentBackgroundColor = Surface,
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding(),
                    bottom = padding.calculateBottomPadding()
                ),
            messageBarState = messageBarState,
            errorMaxLines = 2,
            errorContainerColor = SurfaceError,
            errorContentColor = TextWhite,
            successContainerColor = SurfaceBrand,
            successContentColor = TextPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(
                        top = 12.dp,
                        bottom = 24.dp
                    )
                    .imePadding()

            ) {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ProfileForm(
                        modifier = Modifier.weight(1f),
                        firstName = screenState.firstName,
                        onFirstNameChange = viewModel::updateFirstname,
                        lastName = screenState.lastName,
                        onLastNameChange = viewModel::updateLastname,
                        email = screenState.email,
                        city = screenState.city,
                        onCityChange = viewModel::updateCity,
                        postalCode = screenState.postalCode,
                        onPostalCodeChange = viewModel::updatePostalCode,
                        address = screenState.address,
                        onAddressChange = viewModel::updateAddress,
                        phoneNumber = screenState.phoneNumber?.number,
                        onPhoneNumberChange = viewModel::updatePhoneNumber,
                        country = screenState.country,
                        onCountrySelect = viewModel::updateCountry
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Log.d("tag", "isFormValid -> $isFormValid")
                    PrimaryButton(
                        text = "Update",
                        icon = Resources.Icon.Checkmark,
                        enabled = isFormValid,
                        onClick = {
                            viewModel.updateProfile(
                                onSuccess = {
                                    messageBarState.addSuccess("Profile updated Sucessfully")
                                },
                                onError = {error ->
                                    error?.let {
                                        messageBarState.addError(it)

                                    }
                                }
                            )
                        }
                    )
                }
            }
        }
    }
}