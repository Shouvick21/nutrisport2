package com.nutrisport.chheckout

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.logging.app.Log
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.nutrisport.app.domain.usecases.GetCurrentUserIdUseCases
import com.nutrisport.app.shared.domain.CartItem
import com.nutrisport.app.shared.domain.Country
import com.nutrisport.domain.usecases.CreateOrderItemsUseCase
import com.nutrisport.domain.usecases.GetPaypalApiToken
import com.nutrisport.domain.usecases.UpdateProfileUseCases
import com.shared.app.domain.model.Customer
import com.shared.app.domain.model.Order
import com.shared.app.domain.model.PhoneNumber
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


data class CheckoutScreenState(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val city: String? = null,
    val postalCode: Int? = null,
    val address: String? = null,
    val country: Country = Country.Serbia,
    val phoneNumber: PhoneNumber? = null,
    val cart: List<CartItem> = emptyList(),
)


class CheckOutViewModel(
//    private val customerRepository: CustomerRepository,
//    private val orderRepository: OrderRepository,
    private val createOrderItemsUseCase: CreateOrderItemsUseCase,
    private val getPaypalApiToken: GetPaypalApiToken,
    private val updateProfileUseCases: UpdateProfileUseCases,
    private val savedStateHandle: SavedStateHandle,
    private val getUserDetailsUseCases: GetUserDetailsUseCases,
    private val getCurrentUserIdUseCases: GetCurrentUserIdUseCases,
//    private val paypalApi: PaypalApiService,
) : ViewModel() {

    //    var screenReady: RequestState<Unit> by mutableStateOf(RequestState.Loading)
    var screenState: CheckoutScreenState by mutableStateOf(CheckoutScreenState())
        private set

    val totalAmount = savedStateHandle.get<String>("totalAmount") ?: ""

    private val _apiState = MutableStateFlow<UIState>(UIState.Idle)
    val apiState = _apiState.asStateFlow()

    private val _payOnDeliveryApiState = MutableStateFlow<UIState>(UIState.Idle)
    val payOnDeliveryApiState = _payOnDeliveryApiState.asStateFlow()


    val isFormValid: Boolean
        get() = with(screenState) {
            firstName.length in 3..50 &&
                    lastName.length in 3..50 &&
                    city?.length in 3..50 &&
                    postalCode != null || postalCode?.toString()?.length in 3..8 &&
                    address?.length in 3..50 &&
                    phoneNumber?.number?.length in 5..30
        }

    init {
        Log.d("tag", "totalAmount -> $totalAmount")

        viewModelScope.launch {
            val userId = getCurrentUserIdUseCases()
            userId?.let { id ->
                getUserDetailsUseCases(id).collect { result ->
                    when (result) {
                        NetworkResult.Empty -> {}
                        is NetworkResult.Error -> {
                            _apiState.value = UIState.Error(
                                message = result.errorResponse.title ?: "",
                                errorCode = result.errorResponse.statusCode
                            )
                        }

                        NetworkResult.Loading -> {
                            _apiState.value = UIState.Loading
                        }

                        is NetworkResult.Success -> {
                            val data = result.data
                            data.let { fetchedCustomer ->
                                screenState = CheckoutScreenState(
                                    id = fetchedCustomer.id,
                                    firstName = fetchedCustomer.firstName,
                                    lastName = fetchedCustomer.lastName,
                                    email = fetchedCustomer.email,
                                    city = fetchedCustomer.city,
                                    postalCode = fetchedCustomer.postalCode,
                                    address = fetchedCustomer.address,
                                    phoneNumber = fetchedCustomer.phoneNumber,
                                    country = Country.entries.firstOrNull { it.dialCode == fetchedCustomer.phoneNumber?.countryCode }
                                        ?: Country.Serbia,
                                    cart = fetchedCustomer.cart
                                )
                            }
                            _apiState.value = UIState.Success
                        }
                    }
                }
            }
        }


//        viewModelScope.launch {
//            paypalApi.fetchAccessToken(
//                onSuccess = { token ->
//                    println("TOKEN RECEIVED: $token")
//                },
//                onError = { message ->
//                    println(message)
//                }
//            )
//        }
//        viewModelScope.launch {
//            customerRepository.readCustomerFlow().collectLatest { data ->
//                if (data.isSuccess()) {
//                    val fetchedCustomer = data.getSuccessData()
//                    screenState = CheckoutScreenState(
//                        id = fetchedCustomer.id,
//                        firstName = fetchedCustomer.firstName,
//                        lastName = fetchedCustomer.lastName,
//                        email = fetchedCustomer.email,
//                        city = fetchedCustomer.city,
//                        postalCode = fetchedCustomer.postalCode,
//                        address = fetchedCustomer.address,
//                        phoneNumber = fetchedCustomer.phoneNumber,
//                        country = Country.entries.firstOrNull { it.dialCode == fetchedCustomer.phoneNumber?.countryCode }
//                            ?: Country.Serbia,
//                        cart = fetchedCustomer.cart
//                    )
//                    screenReady = RequestState.Success(Unit)
//                } else if (data.isError()) {
//                    screenReady = RequestState.Error(data.getErrorMessage())
//                }
//            }
//        }
    }


    fun updateFirstName(value: String) {
        screenState = screenState.copy(firstName = value)
    }

    fun updateLastName(value: String) {
        screenState = screenState.copy(lastName = value)
    }

    fun updateCity(value: String) {
        screenState = screenState.copy(city = value)
    }

    fun updatePostalCode(value: Int?) {
        screenState = screenState.copy(postalCode = value)
    }

    fun updateAddress(value: String) {
        screenState = screenState.copy(address = value)
    }

    fun updateCountry(value: Country) {
        screenState = screenState.copy(
            country = value,
            phoneNumber = screenState.phoneNumber?.copy(
                countryCode = value.dialCode,

                )
        )
    }

    fun updatePhoneNumber(value: String) {
        screenState = screenState.copy(
            phoneNumber = PhoneNumber(
                countryCode = screenState.country.dialCode,
                number = value
            )
        )
    }

    private fun updateCustomer(
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ) {
        viewModelScope.launch {
            val customer = Customer(
                id = screenState.id,
                firstName = screenState.firstName,
                lastName = screenState.lastName,
                email = screenState.email,
                city = screenState.city,
                postalCode = screenState.postalCode,
                address = screenState.address,
                phoneNumber = screenState.phoneNumber
            )
            updateProfileUseCases(customer).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {

                    }

                    is NetworkResult.Loading -> {

                    }

                    is NetworkResult.Success -> {

                    }
                }
            }
        }
    }

    private fun createTheOrder(
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ) {
        viewModelScope.launch {
            val order = Order(
                customerId = screenState.id,
                items = screenState.cart,
                totalAmount = savedStateHandle.get<String>("totalAmount")?.toDoubleOrNull()
                    ?: 0.0
            )
            createOrderItemsUseCase(order).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {
                    onError(result.errorResponse.title ?: "")
                    }

                    is NetworkResult.Loading -> {

                    }

                    is NetworkResult.Success -> {
                        onSuccess()
                    }
                }
            }

        }
    }

//    fun payWithPayPal(
//        onSuccess: () -> Unit,
//        onError: (String) -> Unit,
//    ){
//        val totalAmount = savedStateHandle.get<String>("totalAmount")
//        if (totalAmount != null){
//            viewModelScope.launch {
//                paypalApi.beginCheckout(
//                    amount = Amount(currencyCode = "USD", value = totalAmount),
//                    fullName = "${screenState.firstName} ${screenState.lastName}",
//                    shippingAddress = ShippingAddress(
//                        addressLine1 = screenState.address ?: "Unknown address",
//                        city = screenState.city ?: "Unknown city",
//                        state = screenState.country.name,
//                        postalCode = screenState.postalCode.toString(),
//                        countryCode = screenState.country.code
//                    ),
//                    onSuccess = onSuccess,
//                    onError = onError
//                )
//            }
//        }else{
//            onError("Total amount count't be calculated")
//        }
//    }

    fun payOnDelivery(
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ) {
        viewModelScope.launch {
            val customer = Customer(
                id = screenState.id,
                firstName = screenState.firstName,
                lastName = screenState.lastName,
                email = screenState.email,
                city = screenState.city,
                postalCode = screenState.postalCode,
                address = screenState.address,
                phoneNumber = screenState.phoneNumber,
                cart = listOf<CartItem>()
            )
            updateProfileUseCases(customer).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {

                    }

                    is NetworkResult.Loading -> {

                    }

                    is NetworkResult.Success -> {
                        val order = Order(
                            customerId = screenState.id,
                            items = screenState.cart,
                            totalAmount = savedStateHandle.get<String>("totalAmount")?.toDoubleOrNull()
                                ?: 0.0
                        )
                        createOrderItemsUseCase(order).collect { result ->
                            when (result) {
                                is NetworkResult.Empty -> {}
                                is NetworkResult.Error -> {
                                    Log.d("tag", "L325 executed")

                                    onError(result.errorResponse.title ?: "")
                                }

                                is NetworkResult.Loading -> {

                                }

                                is NetworkResult.Success -> {
                                    Log.d("tag", "L333 executed")
                                    onSuccess()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}