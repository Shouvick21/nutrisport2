package com.nutrisport.app.shared.domain

import com.nutrisport2.app.shared_resorce.Resources
import org.jetbrains.compose.resources.DrawableResource


enum class Country(
    val dialCode :  Int,
    val code : String,
    val flag : DrawableResource
) {
    Serbia(
        dialCode = 381,
        code = "RS",
        flag = Resources.Flag.serbia
    ),
    India(
        dialCode = 91,
        code = "IN",
        flag = Resources.Flag.india
    ),
    Usa(
        dialCode = 1,
        code = "US",
        flag = Resources.Flag.serbia
    ),
}

