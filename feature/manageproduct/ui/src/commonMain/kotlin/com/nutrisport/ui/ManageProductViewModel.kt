package com.nutrisport.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.app.shared.domain.ProductCategory
import com.nutrisport.domain.usecases.CreateProductUseCase
import com.nutrisport.domain.usecases.DeleteImageFromStorageUseCase
import com.nutrisport.domain.usecases.DeleteProductUseCase
import com.nutrisport.domain.usecases.GetSingleProductUseCase
import com.nutrisport.domain.usecases.UpdateProductUseCase
import com.nutrisport.domain.usecases.UploadImageInStorageUseCase
import dev.gitlive.firebase.storage.File
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class ManageProductState @OptIn(
    ExperimentalTime::class,
    ExperimentalUuidApi::class
) constructor(
    val id: String = Uuid.random().toHexString(),
    val createdAt: Long = Clock.System.now().toEpochMilliseconds(),
    val title: String = "",
    val description: String = "",
    val thumbnail: String = "thumbnail image",
    val category: ProductCategory = ProductCategory.Protein,
    val flavors: String = "",
    val weight: Int? = null,
    val price: Double = 0.0,
    val isNew: Boolean = false,
    val isPopular: Boolean = false,
    val isDiscounted: Boolean = false
)

class ManageProductViewModel(
    private val createProductUseCase: CreateProductUseCase,
    private val uploadImageInStorageUseCase: UploadImageInStorageUseCase,
    private val deleteImageFromStorageUseCase: DeleteImageFromStorageUseCase,
    private val getSingleProductUseCase: GetSingleProductUseCase,
    private val updateProductUseCase: UpdateProductUseCase,
    private val deleteProductUseCase: DeleteProductUseCase,
    private val saveStateHandler: SavedStateHandle
) : ViewModel() {

    val productId = saveStateHandler?.get<String>("id") ?: ""
    
//    val isRefreshNeeded = saveStateHandler.getMutableStateFlow<Boolean>(
//        "isRefreshNeeded",
//        initialValue =
//    )
    var screenState = MutableStateFlow(ManageProductState())
        private set

    var apiState = MutableStateFlow<UIState>(UIState.Idle)
        private set
    var thumbnailUploaderState = MutableStateFlow<UIState>(UIState.Idle)
        private set

    init {
        productId?.takeIf { it.isNotEmpty() }?.let { id ->
            getSingleProduct(id)
        }
    }
    
    
    fun getSingleProduct(id: String){
        viewModelScope.launch {
            getSingleProductUseCase(id).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }

                    is NetworkResult.Success -> {
                        apiState.value = UIState.Success
                        result.data.let { product ->
                            updateId(product.id)
                            updateTitle(product.title)
                            updateCreatedAt(product.createdAt)
                            updateDescription(product.description)
                            updateThumbnail(product.thumbnail)
                            updateThumbnailUploaderState(UIState.Success)
                            updateCategory(ProductCategory.valueOf(product.category))
                            updateFlavors(product.flavors?.joinToString(",") ?: "")
                            updateWeight(product.weight)
                            updatePrice(product.price)
                            updateNew(product.isNew)
                            updatePopular(product.isPopular)
                            updateDiscounted(product.isDiscounted)
                        }

                    }

                    is NetworkResult.Error -> {
                        apiState.value = UIState.Error(
                            message = result.errorResponse.title ?: "",
                            errorCode = result.errorResponse.statusCode
                        )
                    }

                }
            }
        }

    }

    val isFormValid: StateFlow<Boolean> = screenState
        .map { state ->
            state.title.isNotEmpty() &&
                    state.description.isNotEmpty() &&
                    state.thumbnail.isNotEmpty() &&
                    state.price != 0.0
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    fun updateId(value: String) {
        screenState.update { it.copy(id = value) }
    }

    fun updateCreatedAt(value: Long) {
        screenState.update { it.copy(createdAt = value) }

    }

    fun updateTitle(value: String) {
        screenState.update { it.copy(title = value) }

    }

    fun updateDescription(value: String) {
        screenState.update { it.copy(description = value) }

    }

    fun updateThumbnail(value: String) {
        screenState.update { it.copy(thumbnail = value) }

    }

    fun updateThumbnailUploaderState(value: UIState) {
        thumbnailUploaderState.value = value
    }

    fun updateCategory(value: ProductCategory) {
        screenState.update { it.copy(category = value) }

    }

    fun updateFlavors(value: String) {
        screenState.update { it.copy(flavors = value) }

    }

    fun updateWeight(value: Int?) {
        screenState.update { it.copy(weight = value) }

    }

    fun updatePrice(value: Double) {
        screenState.update { it.copy(price = value) }

    }

    fun updateNew(value: Boolean) {
        screenState.update { it.copy(isNew = value) }

    }

    fun updatePopular(value: Boolean) {
        screenState.update { it.copy(isPopular = value) }

    }

    fun updateDiscounted(value: Boolean) {
        screenState.update { it.copy(isDiscounted = value) }

    }

    fun createProduct(
        onSuccess: () -> Unit,
        onError: (String?) -> Unit
    ) {
        viewModelScope.launch {
            val product = Product(
                id = screenState.value.id,
                createdAt = screenState.value.createdAt,
                title = screenState.value.title,
                description = screenState.value.description,
                thumbnail = screenState.value.thumbnail,
                category = screenState.value.category.name,
                flavors = screenState.value.flavors.split(","),
                weight = screenState.value.weight,
                price = screenState.value.price,
                isPopular = screenState.value.isPopular,
                isDiscounted = screenState.value.isDiscounted,
                isNew = screenState.value.isNew
            )
            createProductUseCase(product = product).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}

                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }

                    is NetworkResult.Success -> {
                        apiState.value = UIState.Idle
                        onSuccess()
                    }

                    is NetworkResult.Error -> {
                        onError(result.errorResponse.title)
                    }
                }

            }
        }
    }

    fun uploadImageInStorage(
        file: File?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (file == null) {
            updateThumbnailUploaderState(
                UIState.Error(
                    "File is null. Error while selecting an image",
                    400
                )
            )
            return
        }
        updateThumbnailUploaderState(UIState.Loading)
        viewModelScope.launch {
            try {
                val downloadUrl = uploadImageInStorageUseCase(file)
                if (downloadUrl.isNullOrEmpty()) {
                    throw Exception("Failer to Retrive a Download url")
                }
                onSuccess()
                updateThumbnailUploaderState(UIState.Success)
                updateThumbnail(value = downloadUrl)

            } catch (e: Exception) {

            }
        }
    }

    fun deleteThumbnailImage(onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            deleteImageFromStorageUseCase(
                downloadUrl = screenState.value.thumbnail,
                onSuccess = {
                    updateThumbnail("")
                    updateThumbnailUploaderState(UIState.Idle)
                    onSuccess()
                },
                onError = {
                    onError(it)
                }
            )
        }
    }

    fun updateProduct( onSuccess: () -> Unit,onError: (String) -> Unit){
        viewModelScope.launch {
            val product = Product(
                id = screenState.value.id,
                createdAt = screenState.value.createdAt,
                title = screenState.value.title,
                description = screenState.value.description,
                thumbnail = screenState.value.thumbnail,
                category = screenState.value.category.name,
                flavors = screenState.value.flavors.split("'"),
                weight = screenState.value.weight,
                price = screenState.value.price,
                isPopular = screenState.value.isPopular,
                isDiscounted = screenState.value.isDiscounted,
                isNew = screenState.value.isNew
            )
            updateProductUseCase(product).collect { result ->
                when(result){
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }
                    is NetworkResult.Success<*> -> {
                        apiState.value = UIState.Success
                        onSuccess()
                    }
                    is NetworkResult.Error -> {
                        apiState.value = UIState.Idle
                        onError(result.errorResponse.title ?: "Unknown Problem Occur")
                    }

                }
            }
        }
    }

    fun deleteProduct(onSuccess: () -> Unit,onError: (String) -> Unit){
        viewModelScope.launch {
            deleteProductUseCase(screenState.value.id).collect { result ->
                when(result){
                    is NetworkResult.Empty -> TODO()
                    is NetworkResult.Error -> {
                        apiState.value = UIState.Idle
                        onError(result.errorResponse.title ?: "Unknown Problem Occur")
                    }
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }
                    is NetworkResult.Success<*> -> {
                        apiState.value = UIState.Success
                        onSuccess()
                    }
                }

            }
        }
    }
}