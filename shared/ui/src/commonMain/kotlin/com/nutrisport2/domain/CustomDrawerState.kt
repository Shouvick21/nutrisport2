package com.nutrisport2.domain

enum class CustomDrawerState {
    OPENED,
    CLOSED
}

fun CustomDrawerState.isOpen() : Boolean{
    return this == CustomDrawerState.OPENED
}

fun CustomDrawerState.opposite() : CustomDrawerState{
    return if (this == CustomDrawerState.OPENED ) CustomDrawerState.CLOSED else CustomDrawerState.OPENED
}