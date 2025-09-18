package com.app.k1.ed.buildapp.ui.screens

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.app.k1.ed.buildapp.ui.nav.NavGraph

@Composable
fun RootScreen(

) {
    val navController = rememberNavController()
    AppContent(navController = navController)
}

@SuppressLint("ContextCastToActivity")
@Composable
fun AppContent(
    navController: NavHostController,
) {
    val activity = LocalContext.current as Activity

    Scaffold(
        bottomBar = {}
    ) { paddingValues ->
        NavGraph(
            navController = navController,
            modifier = Modifier.padding(paddingValues),
        )
    }
}