package com.nutrisport.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.nutrisport.app.domain.usecases.GetCurrentUserIdUseCases
import com.nutrisport.app.shared.domain.Country
import com.nutrisport.domain.usecases.UpdateProfileUseCases
import com.shared.app.domain.model.Customer
import com.shared.app.domain.model.PhoneNumber
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileScreenState(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val city: String? = null,
    val postalCode: Int? = null,
    val address: String? = null,
    val country: Country = Country.Serbia,
    val phoneNumber: PhoneNumber? = null
)

class ProfileViewModel(
    private val updateProfileUseCases: UpdateProfileUseCases,
    private val getUserDetailsUseCases: GetUserDetailsUseCases,
    private val getCurrentUserIdUseCases : GetCurrentUserIdUseCases
) : ViewModel() {

    var screenState = MutableStateFlow(ProfileScreenState())
        private set

    var apiState  = MutableStateFlow<UIState>(UIState.Idle)
        private set

    val isFormValid : StateFlow<Boolean> = screenState.map { state ->
        state.firstName.length in 3..50 &&
                state.lastName.length in 3..50 &&
                state.city?.length in 3..50 &&
                state.postalCode != null || state.postalCode?.toString()?.length in 3..8 &&
                state.address?.length in 3..50 &&
                state.phoneNumber?.number?.length == 10
    }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    fun updateFirstname(value: String) {
        screenState.update { it.copy(firstName = value) }
    }

    fun updateLastname(value: String) {
        screenState.update { it.copy(lastName = value) }
    }

    fun updateCity(value: String) {
        screenState.update { it.copy(city = value) }

    }

    fun updatePostalCode(value: Int?) {
        screenState.update { it.copy(postalCode = value) }
    }

    fun updateAddress(value: String) {
        screenState.update { it.copy(address = value) }

    }
    fun updateId(value: String){
        screenState.update { it.copy(id = value) }

    }

    fun updateCountry(value: Country) {
        screenState.update {
            it.copy(
                country = value, phoneNumber = it.phoneNumber?.copy(
                    countryCode = value.dialCode

                )
            )
        }
    }

    fun updatePhoneNumber(value: String) {
        screenState.update {
            it.copy(
                phoneNumber = PhoneNumber(
                    countryCode = it.country.dialCode,
                    number = value
                )
            )
        }
    }

    init {

        getCurrentUserIdUseCases()?.let {
            updateId(it)
            getProfileDetails(it)

        }
    }

    fun getProfileDetails(id : String){
        viewModelScope.launch {
            getUserDetailsUseCases(id).collect { result ->
                when(result){
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {
                        apiState.value = UIState.Error(
                            message = result.errorResponse.title ?: "",
                            errorCode = result.errorResponse.statusCode,
                        )
                    }
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }
                    is NetworkResult.Success -> {
                        apiState.value  = UIState.Idle
                        result.data?.let { customer ->
                            screenState.value = ProfileScreenState(
                                id = customer.id,
                                firstName = customer.firstName,
                                lastName = customer.lastName,
                                email = customer.email,
                                city = customer.city,
                                postalCode = customer.postalCode,
                                address = customer.address,
                                country = Country.entries.firstOrNull { it.dialCode == customer.phoneNumber?.countryCode }
                                    ?: Country.Serbia,
                                phoneNumber = customer.phoneNumber
                            )
//                            updatePhoneNumber(customer.phoneNumber)
                        }


                    }
                }
            }
        }
    }

    fun updateProfile(onSuccess : () -> Unit , onError: (String?) -> Unit) {
        viewModelScope.launch {
            val customer = Customer(
                id = screenState.value.id,
                firstName = screenState.value.firstName,
                lastName = screenState.value.lastName,
                email = screenState.value.email,
                city = screenState.value.city,
                postalCode = screenState.value.postalCode,
                address = screenState.value.address,
                phoneNumber = screenState.value.phoneNumber,
            )
            updateProfileUseCases(customer).collect { result ->
                when(result){
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {
                        onError(result.errorResponse.title)
                    }
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }
                    is NetworkResult.Success -> {
                        apiState.value = UIState.Idle
                        onSuccess()

                    }
                }
            }


        }
    }
}