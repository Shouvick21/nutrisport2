package com.nutrisport.ui


import ContentWithMessageBar
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.core_network.app.apiResponseHandle.UIState
import com.logging.app.Log
import com.nutrisport.app.shared.BorderIdle
import com.nutrisport.app.shared.ButtonPrimary
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.IconPrimary
import com.nutrisport.app.shared.Surface
import com.nutrisport.app.shared.SurfaceBrand
import com.nutrisport.app.shared.SurfaceDarker
import com.nutrisport.app.shared.SurfaceError
import com.nutrisport.app.shared.SurfaceLighter
import com.nutrisport.app.shared.SurfaceSecondary
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared.TextSecondary
import com.nutrisport.app.shared.TextWhite
import com.nutrisport.app.shared.component.dialog.CategoryDialog
import com.nutrisport.app.shared.domain.ProductCategory
import com.nutrisport.app.shared_resorce.BebasNueeFont
import com.nutrisport.ui.utils.PhotoPicker
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.component.AlertTextField
import com.nutrisport2.component.CustomTextField
import com.nutrisport2.component.ErrorCard
import com.nutrisport2.component.LoadingCard
import com.nutrisport2.component.PrimaryButton
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import rememberMessageBarState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageProductScreen(
    id: String? = null,
    navigateBack: () -> Unit,
    previousScreenRefresh: () -> Unit
) {
    val viewModel = koinViewModel<ManageProductViewModel>()
    val scope = rememberCoroutineScope()
    val messageBarState = rememberMessageBarState()
    var showCategoryDialog by remember { mutableStateOf(false) }
//    var category by remember { mutableStateOf(ProductCategory.Protein) }
    val screenState by viewModel.screenState.collectAsState()
    val isFormValid by viewModel.isFormValid.collectAsState()
    val thumbnailUploderState = viewModel.thumbnailUploaderState.collectAsState()
    var dropDownMenuOpen by remember { mutableStateOf(false) }

    val photoPicker = koinInject<PhotoPicker>()
    photoPicker.InitializePhotoPicker { file ->
        viewModel.uploadImageInStorage(
            file = file,
            onSuccess = {
                messageBarState.addSuccess("ThumbNail uploaded successfully")
            },
            onError = { message ->
                messageBarState.addError(message)
            }
        )
    }


    AnimatedVisibility(
        visible = showCategoryDialog
    ) {
        CategoryDialog(
            category = screenState.category,
            onDismiss = {
                showCategoryDialog = false
            },
            onConfirmClick = { selctedCategory ->
                viewModel.updateCategory(selctedCategory)
                showCategoryDialog = false
            }
        )
    }

    Scaffold(
        containerColor = Surface,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (id == null) "New Product" else "Edit Product",
                        fontFamily = BebasNueeFont(),
                        fontSize = FontSize.LARGE,
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            photoPicker.close()
                            navigateBack()
                        }
                    ) {
                        Icon(
                            painter = painterResource(Resources.Icon.BackArrow),
                            contentDescription = "close icon",
                            tint = IconPrimary
                        )
                    }
                },
                actions = {
                    id.takeIf { it != null }?.let {
                        Box() {
                            IconButton(
                                onClick = { dropDownMenuOpen = true }
                            ) {
                                Icon(
                                    painter = painterResource(Resources.Icon.VerticalMenu),
                                    contentDescription = "vertical menu icon",
                                    tint = IconPrimary
                                )
                            }
                            DropdownMenu(
                                containerColor = Surface,
                                expanded = dropDownMenuOpen,
                                onDismissRequest = { dropDownMenuOpen = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(text = "Delete", color = TextPrimary) },
                                    leadingIcon = {
                                        Icon(
                                            modifier = Modifier.size(14.dp),
                                            painter = painterResource(Resources.Icon.Delete),
                                            contentDescription = "vertical menu icon",
                                            tint = IconPrimary
                                        )
                                    },
                                    onClick = {
                                        dropDownMenuOpen = false
                                        viewModel.deleteProduct(
                                            onSuccess = {
                                                scope.launch {
                                                    messageBarState.addSuccess("product Deleted Sucessfully")
                                                    delay(2000)
                                                    previousScreenRefresh()
                                                }

                                            },
                                            onError = { message ->
                                                messageBarState.addError("Some Error Occurs")
                                            }
                                        )
                                    }
                                )

                            }
                        }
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
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding(),
                    bottom = padding.calculateBottomPadding()
                ),
            contentBackgroundColor = Surface,
            messageBarState = messageBarState,
            errorMaxLines = 2,
            errorContainerColor = SurfaceError,
            errorContentColor = TextWhite,
            successContainerColor = SurfaceBrand,
            successContentColor = TextPrimary
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .padding(
                        bottom = 24.dp,
                        top = 12.dp
                    )
                    .imePadding()
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .clip(RoundedCornerShape(size = 12.dp))
                            .border(
                                width = 1.dp,
                                color = BorderIdle,
                                shape = RoundedCornerShape(size = 12.dp)
                            )
                            .background(SurfaceLighter)
                            .clickable(
                                enabled = thumbnailUploderState.value == UIState.Idle
                            ) {
                                Log.d("tag", "photoPicker open btn pressed")
                                photoPicker.open()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        when (thumbnailUploderState.value) {
                            is UIState.Idle -> {
                                Icon(
                                    modifier = Modifier.size(24.dp),
                                    painter = painterResource(Resources.Icon.Plus),
                                    contentDescription = "plus icon",
                                    tint = IconPrimary
                                )
                            }

                            is UIState.Loading -> {
                                LoadingCard(modifier = Modifier.fillMaxSize())
                            }

                            is UIState.Success -> {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.TopEnd
                                ) {
                                    AsyncImage(
                                        modifier = Modifier.fillMaxSize(),
                                        model = ImageRequest.Builder(
                                            LocalPlatformContext.current
                                        ).data(screenState.thumbnail)
                                            .crossfade(enable = true)
                                            .build(),
                                        contentDescription = "Product thumbnail image",
                                        contentScale = ContentScale.Crop
                                    )
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(size = 6.dp))
                                            .padding(
                                                top = 12.dp,
                                                end = 12.dp
                                            )
                                            .background(ButtonPrimary)
                                            .clickable {
                                                viewModel.deleteThumbnailImage(
                                                    onSuccess = { messageBarState.addSuccess("Thumbnail removed successfully.") },
                                                    onError = { message ->
                                                        messageBarState.addError(
                                                            message
                                                        )

                                                    }
                                                )
                                            }
                                            .padding(all = 12.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            modifier = Modifier.size(14.dp),
                                            painter = painterResource(Resources.Icon.Delete),
                                            contentDescription = "Delete icon"
                                        )
                                    }
                                }
                            }

                            is UIState.Error -> {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    ErrorCard(
                                        modifier = Modifier,
                                        message = (thumbnailUploderState.value as UIState.Error).message
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    TextButton(
                                        onClick = {
                                            viewModel.updateThumbnailUploaderState(value = UIState.Idle)
                                            photoPicker.close()

                                        },

                                        ) {
                                        Text(
                                            text = "Try Agian",
                                            fontSize = FontSize.SMALL,
                                            color = TextSecondary
                                        )
                                    }
                                }

                            }
                        }
                    }

                    CustomTextField(
                        value = screenState.title,
                        onValueChange = viewModel::updateTitle,
                        placeholder = "Title",
                    )
                    CustomTextField(
                        modifier = Modifier.height(168.dp),
                        value = screenState.description,
                        onValueChange = viewModel::updateDescription,
                        placeholder = "Description",
                        expanded = true
                    )
                    AlertTextField(
                        modifier = Modifier.fillMaxWidth(),
                        text = screenState.category.title,
                        onClick = { showCategoryDialog = true },
                    )

                    AnimatedVisibility(
                        visible = screenState.category != ProductCategory.Accessories
                    ) {
                        Column {
                            CustomTextField(
                                value = "${screenState.weight ?: ""}",
                                onValueChange = {
                                    viewModel.updateWeight(it.toIntOrNull() ?: 0)
                                },
                                placeholder = "Weight (optional)",
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Number
                                )
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            CustomTextField(
                                value = screenState.flavors,
                                onValueChange = viewModel::updateFlavors,
                                placeholder = "Flavors (Optional)",
                            )
                        }

                    }

                    CustomTextField(
                        value = "${screenState.price ?: ""}",
                        onValueChange = { value ->
                            if (value.isEmpty() || value.toDoubleOrNull() != null) {
                                viewModel.updatePrice(value.toDoubleOrNull() ?: 0.00)
                            }
                        },
                        placeholder = "Price",
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                modifier = Modifier.padding(start = 12.dp),
                                text = "New",
                                fontSize = FontSize.REGULAR,
                                color = TextPrimary
                            )
                            Switch(
                                checked = screenState.isNew,
                                onCheckedChange = viewModel::updateNew,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = SurfaceSecondary,
                                    uncheckedTrackColor = SurfaceDarker,
                                    checkedThumbColor = Surface,
                                    uncheckedThumbColor = Surface,
                                    checkedBorderColor = SurfaceSecondary,
                                    uncheckedBorderColor = SurfaceDarker
                                )
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                modifier = Modifier.padding(start = 12.dp),
                                text = "Popular",
                                fontSize = FontSize.REGULAR,
                                color = TextPrimary
                            )
                            Switch(
                                checked = screenState.isPopular,
                                onCheckedChange = viewModel::updatePopular,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = SurfaceSecondary,
                                    uncheckedTrackColor = SurfaceDarker,
                                    checkedThumbColor = Surface,
                                    uncheckedThumbColor = Surface,
                                    checkedBorderColor = SurfaceSecondary,
                                    uncheckedBorderColor = SurfaceDarker
                                )
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                modifier = Modifier.padding(start = 12.dp),
                                text = "Discounted",
                                fontSize = FontSize.REGULAR,
                                color = TextPrimary
                            )
                            Switch(
                                checked = screenState.isDiscounted,
                                onCheckedChange = viewModel::updateDiscounted,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = SurfaceSecondary,
                                    uncheckedTrackColor = SurfaceDarker,
                                    checkedThumbColor = Surface,
                                    uncheckedThumbColor = Surface,
                                    checkedBorderColor = SurfaceSecondary,
                                    uncheckedBorderColor = SurfaceDarker
                                )
                            )
                        }
                    }
                }
                PrimaryButton(
                    text = if (id == null) "Add New Product" else "Update Product",
//                    text = "Add New Product",
                    icon = if (id == null) Resources.Icon.Plus else Resources.Icon.Checkmark,
                    enabled = isFormValid,
                    onClick = {
                        if (id == null) {
                            viewModel.createProduct(
                                onSuccess = {
                                    scope.launch {
                                        messageBarState.addSuccess("Product Successfully added!")
                                        delay(2000)
                                        previousScreenRefresh()
                                    }
                                },
                                onError = { message ->
                                    message?.let {
                                        messageBarState.addError(it)
                                    }
                                }
                            )
                        } else {
                            viewModel.updateProduct(
                                onSuccess = {
                                    scope.launch {
                                        messageBarState.addSuccess("Product Successfully updated")
                                        delay(2000)
                                        previousScreenRefresh()
                                    }
                                },
                                onError = { message ->
                                    messageBarState.addSuccess(message)
                                }
                            )
                        }
                    }
                )
            }
        }
    }
}