package com.example.scocialmidiaapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.scocialmidiaapp.ui.personal_information.SignIn
import com.example.scocialmidiaapp.ui.personal_information.SignUp
import com.example.scocialmidiaapp.ui.screen.ChatDetailsScreen
import com.example.scocialmidiaapp.ui.screen.ChatListScreen
import com.example.scocialmidiaapp.ui.screen.UserSelectionScreen


@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "signIn") {
        composable("signIn") { SignIn(navController) }
        composable("signUp") { SignUp(navController) }
        composable("chatList") { ChatListScreen(navController) }
        composable("chatDetails") { ChatDetailsScreen(navController) }
        composable("userSelection") { UserSelectionScreen(navController) }
    }
}

