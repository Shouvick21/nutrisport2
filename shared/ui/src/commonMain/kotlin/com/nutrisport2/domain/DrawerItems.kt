package com.nutrisport2.domain

import com.nutrisport2.app.shared_resorce.Resources
import org.jetbrains.compose.resources.DrawableResource

enum class DrawerItems(
    val title : String,
    val icon : DrawableResource
){
    Profile(
        title = "Profile",
        icon = Resources.Icon.Person
    ),
    Blog(
        title = "Blog",
        icon = Resources.Icon.Book
    ),
    Locations(
        title = "Location",
        icon = Resources.Icon.MapPin
    ),
    Contacts(
        title = "Contacts",
        icon = Resources.Icon.Edit
    ),
    SignOut(
        title = "SignOut",
        icon = Resources.Icon.SignOut
    ),
    Admin(
        title = "Admin",
        icon = Resources.Icon.Unlock
    ),

}