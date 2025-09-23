package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MyApp() {
    val navController = rememberNavController()

    AnimatedNavHost(
        navController = navController,
        startDestination = "page1"
    ) {
        composable(
            route = "page1",
            enterTransition = {
                if (initialState.destination.route == "page2") {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(500))
                } else {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(500))
                }
            },
            exitTransition = {
                if (targetState.destination.route == "page2") {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(500))
                } else {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(500))
                }
            }
        ) { Page1(navController) }

        composable(
            route = "page2",
            enterTransition = {
                if (initialState.destination.route == "page1") {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(500))
                } else {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(500))
                }
            },
            exitTransition = {
                if (targetState.destination.route == "page1") {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(500))
                } else {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(500))
                }
            }
        ) { Page2(navController) }

        composable(
            route = "page3",
            enterTransition = {
                if (initialState.destination.route == "page2") {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(500))
                } else {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(500))
                }
            },
            exitTransition = {
                if (targetState.destination.route == "page2") {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(500))
                } else {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(500))
                }
            }
        ) { Page3(navController) }
    }
}

@Composable
fun Page1(navController: NavHostController) {
    PageScreen(
        title = "Halaman 1",
        onToPage2 = { navController.navigate("page2") },
        onToPage3 = { navController.navigate("page3") }
    )
}

@Composable
fun Page2(navController: NavHostController) {
    PageScreen(
        title = "Halaman 2",
        onToPage1 = { navController.navigate("page1") },
        onToPage3 = { navController.navigate("page3") }
    )
}

@Composable
fun Page3(navController: NavHostController) {
    PageScreen(
        title = "Halaman 3",
        onToPage1 = { navController.navigate("page1") },
        onToPage2 = { navController.navigate("page2") }
    )
}

@Composable
fun PageScreen(
    title: String,
    onToPage1: (() -> Unit)? = null,
    onToPage2: (() -> Unit)? = null,
    onToPage3: (() -> Unit)? = null
) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(title, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(24.dp))
            onToPage1?.let {
                Button(onClick = it, modifier = Modifier.fillMaxWidth()) { Text("Ke Halaman 1") }
            }
            onToPage2?.let {
                Button(onClick = it, modifier = Modifier.fillMaxWidth()) { Text("Ke Halaman 2") }
            }
            onToPage3?.let {
                Button(onClick = it, modifier = Modifier.fillMaxWidth()) { Text("Ke Halaman 3") }
            }
        }
    }
}






