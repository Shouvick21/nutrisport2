package com.example.nutrisport2


import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Stable
import androidx.navigation.NavBackStackEntry

import kotlin.jvm.JvmSuppressWildcards

@Stable
class NavigationTransition {
    val enter: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards EnterTransition?) =

        if (getPlatform() == PlatformName.ANDROID.toString()) {
            {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(durationMillis = 350, easing = LinearOutSlowInEasing)
                )
            }
        } else {
            { null }
        }

    val exit: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards
    ExitTransition?)? =
        if (getPlatform() == PlatformName.ANDROID.toString()) {
            {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> -fullWidth / 3 },
                    animationSpec = tween(durationMillis = 350, easing = LinearOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(durationMillis = 150))
            }
        } else {
            { null }
        }

    val popEnter:
            (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards
            EnterTransition?)? =
        if (getPlatform() == PlatformName.ANDROID.toString()) {
            {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> -fullWidth / 3 },
                    animationSpec = tween(durationMillis = 350, easing = LinearOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(durationMillis = 150))
            }
        } else {
            { null }
        }


    val popExit:
            (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards
            ExitTransition?)? =
        if (getPlatform() == PlatformName.ANDROID.toString()) {
            {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(durationMillis = 350, easing = LinearOutSlowInEasing)
                )
            }
        } else {
            { null }
        }

}