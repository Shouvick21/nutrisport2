package com.shared.app.domain.model

import com.nutrisport.app.shared.domain.CartItem
import kotlinx.serialization.Serializable

@Serializable
data class Customer(
    val id : String,
    val firstName : String,
    val lastName : String,
    val email : String,
    val city : String? = null,
    val postalCode : Int? = null,
    val address : String? = null,
    val phoneNumber : PhoneNumber? = null,
    val cart : List<CartItem> = emptyList(),
    val isAdmin : Boolean = false
)

@Serializable
data class PhoneNumber(
    val countryCode : Int,
    val number: String
)