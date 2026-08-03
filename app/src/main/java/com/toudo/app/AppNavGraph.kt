package com.toudo.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.toudo.core.domain.model.UserType
import com.toudo.core.navigation.GlobalRoutes
import com.toudo.feature.auth.presentation.navigation.authNavGraph
import com.toudo.feature.dashboard.customer.presentation.navigation.customerDashboardNavGraph
import com.toudo.feature.dashboard.merchant.presentation.navigation.merchantDashboardNavGraph

@Composable
fun AppNavGraph(mainViewModel: MainActivityViewModel) {
    val authState by mainViewModel.authState.collectAsStateWithLifecycle()
    val navController = rememberNavController()

    LaunchedEffect(authState) {
        val destination = when(authState) {
            is MainState.Authenticated -> {
                val user = (authState as MainState.Authenticated).currentUser
                if(user.userType == UserType.CUSTOMER)
                    GlobalRoutes.CUSTOMER_DASHBOARD_NAV_GRAPH

                else
                    GlobalRoutes.MERCHANT_DASHBOARD_NAV_GRAPH
            }
            is MainState.Unauthenticated -> GlobalRoutes.AUTH_NAV_GRAPH
            is MainState.Loading -> GlobalRoutes.LOADING_SCREEN
        }

        navController.navigate(destination) {
            popUpTo(navController.graph.startDestinationId) { inclusive = true }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = GlobalRoutes.LOADING_SCREEN
    ) {
        composable(GlobalRoutes.LOADING_SCREEN) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                //Replace later with a lottie animation of the logo
                CircularProgressIndicator()
            }
        }
        authNavGraph(navController)
        customerDashboardNavGraph(navController)
        merchantDashboardNavGraph(navController)
    }
}