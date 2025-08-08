package com.nutrisport2.ui

import kotlinx.serialization.Serializable


@Serializable
sealed class Screens{
    @Serializable
    data object Auth : Screens()

    @Serializable
    data object HomeGraph : Screens()


    @Serializable
    data object ProductsOverView : Screens()


    @Serializable
    data object Cart : Screens()


    @Serializable
    data object Categories : Screens()


    @Serializable
    data object Profile : Screens()

    @Serializable
    data object AdminPanel : Screens()

    @Serializable
    data class ManageProduct(
        val id : String? = null
    ) : Screens()

    @Serializable
    data class Details(
        val id : String
    ) : Screens()
}