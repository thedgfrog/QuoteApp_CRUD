package com.example.quoteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.quoteapp.screens.AddQuoteScreen
import com.example.quoteapp.screens.DisplayQuoteScreen
import com.example.quoteapp.screens.EditQuoteScreen
import com.example.quoteapp.ui.theme.QuoteAppTheme
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContent {
            QuoteAppTheme {
                MyQuoteApp()
            }
        }
    }
}

@Composable
fun MyQuoteApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "display") {
        composable("display") {
            DisplayQuoteScreen(navController)
        }
        composable("add") {
            AddQuoteScreen(navController)
        }
        composable(
            route = "edit/{id}/{quote}/{book}/{author}/{page}/{referenceLink}",
            arguments = listOf(
                navArgument("id") { type = NavType.StringType },
                navArgument("quote") { type = NavType.StringType },
                navArgument("book") { type = NavType.StringType },
                navArgument("author") { type = NavType.StringType },
                navArgument("page") { type = NavType.StringType },
                navArgument("referenceLink") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val args = backStackEntry.arguments!!
            EditQuoteScreen(
                navController,
                Quote(
                    id = args.getString("id") ?: "",
                    quote = args.getString("quote") ?: "",
                    book = args.getString("book") ?: "",
                    author = args.getString("author") ?: "",
                    page = args.getString("page") ?: "",
                    referenceLink = args.getString("referenceLink") ?: ""
                )
            )
        }
    }
}
