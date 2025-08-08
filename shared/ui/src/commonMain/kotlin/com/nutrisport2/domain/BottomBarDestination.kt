package com.nutrisport2.domain

import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.ui.Screens
import org.jetbrains.compose.resources.DrawableResource

enum class BottomBarDestination(
    val icon : DrawableResource,
    val title  : String,
    val screen : Screens
){
    ProductOverView(
        icon = Resources.Icon.Home,
        title = "Nutri Sport",
        screen = Screens.ProductsOverView
    ),
    Cart(
    icon = Resources.Icon.ShoppingCart,
    title = "Cart",
    screen = Screens.Cart
    ),
    Categories(
        icon = Resources.Icon.Categories,
        title = "Categories",
        screen = Screens.Categories
    )
}