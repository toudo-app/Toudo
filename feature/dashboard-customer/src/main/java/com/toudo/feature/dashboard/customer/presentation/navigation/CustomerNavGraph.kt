package com.toudo.feature.dashboard.customer.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.toudo.core.navigation.GlobalRoutes
import com.toudo.feature.dashboard.customer.presentation.screen.HomeScreen

object CustomerRoutes {
    // placeholder. will be replaced with actual routes
    const val HOME_SCREEN = "home_screen"
    const val ORDERS_SCREEN = "orders_screen"
    const val PROFILE_SCREEN = "profile_screen"
}

fun NavGraphBuilder.customerDashboardNavGraph(navController: NavController) {
    navigation(
        route = GlobalRoutes.CUSTOMER_DASHBOARD_NAV_GRAPH,
        startDestination = CustomerRoutes.HOME_SCREEN
    ) {
        composable(CustomerRoutes.HOME_SCREEN) {
            HomeScreen()
        }
        composable(CustomerRoutes.ORDERS_SCREEN) {
//            OrdersScreen()    placeholder
        }
        composable(CustomerRoutes.PROFILE_SCREEN) {
//            ProfileScreen()    placeholder
        }
    }

}