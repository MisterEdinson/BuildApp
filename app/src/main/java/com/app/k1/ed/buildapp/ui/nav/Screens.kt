package com.app.k1.ed.buildapp.ui.nav

open class Screens(
    val route: String,
    val title: String = "",
    val icon: Int = 0,
) {
    object SplashScreen : Screens(
        route = "splash_screen",
    )
}