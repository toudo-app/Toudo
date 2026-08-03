package com.toudo.feature.auth.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.toudo.core.navigation.GlobalRoutes
import com.toudo.feature.auth.presentation.frontdoor.FrontDoorScreen
import com.toudo.feature.auth.presentation.signup.SignUpScreen

object AuthRoutes {
    const val FRONT_DOOR_SCREEN = "front_door_screen"
    const val SIGN_UP_SCREEN = "sign_up_screen"
}


fun NavGraphBuilder.authNavGraph(navController: NavController) {
    navigation(route = GlobalRoutes.AUTH_NAV_GRAPH, startDestination = AuthRoutes.FRONT_DOOR_SCREEN) {
        composable(AuthRoutes.FRONT_DOOR_SCREEN) {
            FrontDoorScreen(
                onNavigateToSignUpScreen = { navController.navigate(AuthRoutes.SIGN_UP_SCREEN) },
            )
        }
        composable(AuthRoutes.SIGN_UP_SCREEN) {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }
    }
}

