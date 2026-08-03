package com.toudo.feature.dashboard.merchant.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.toudo.core.navigation.GlobalRoutes
import com.toudo.feature.dashboard.merchant.presentation.screen.HomeScreen

object MerchantRoutes {
    // placeholder. will be replaced with actual routes
    const val HOME_SCREEN = "home_screen"
    const val ORDERS_SCREEN = "orders_screen"
    const val PROFILE_SCREEN = "profile_screen"
}

fun NavGraphBuilder.merchantDashboardNavGraph(navController: NavController) {
    navigation(
        route = GlobalRoutes.MERCHANT_DASHBOARD_NAV_GRAPH,
        startDestination = MerchantRoutes.HOME_SCREEN
    ) {
        composable(MerchantRoutes.HOME_SCREEN) {
            HomeScreen()
        }
        composable(MerchantRoutes.ORDERS_SCREEN) {
//            OrdersScreen()    placeholder
        }
        composable(MerchantRoutes.PROFILE_SCREEN) {
//            ProfileScreen()    placeholder
        }

    }
}