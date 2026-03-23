package com.debaxyz.tense.components.topAppBar

import android.content.Intent

import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.vector.ImageVector

import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.NavGraph.Companion.findStartDestination

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding

import com.debaxyz.tense.activities.SecondActivity
import com.debaxyz.tense.components.navigationBar.screen.PastScreen
import com.debaxyz.tense.components.navigationBar.screen.FutureScreen
import com.debaxyz.tense.components.navigationBar.screen.PresentScreen

sealed class Screen(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Present : Screen("present", "Present", Icons.Filled.Home, Icons.Outlined.Home)
    object Past : Screen("past", "Past", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder)
    object Future : Screen("future", "Future", Icons.Filled.Star, Icons.Outlined.StarBorder)
}

val bottomNavItems = listOf(Screen.Present, Screen.Past, Screen.Future)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    
    
    Scaffold(
        
        topBar = {
            TopAppBar( modifier = Modifier.fillMaxWidth().padding(16.dp) .height(80.dp),
             //  .width(150.dp),
                title = { 
                    // Dynamically set title based on current destination
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentDestination = navBackStackEntry?.destination
                    
                    val currentScreen = bottomNavItems.find { screen ->
                        currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    }
                    
                    Text(currentScreen?.label ?: "Debashis")
                    
                },
               
                
                navigationIcon = { 
                    FilledTonalIconButton(onClick = { /* handle back */ },
                          modifier = Modifier.size(35.dp)) {
                        //  Spacer(modifier = Modifier.height(16.dp))  
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            modifier = Modifier.size(17.dp) // Custom icon size
                          //  color = colorResource(id = R.color.A400)
                            
                        )
                    }
                    Spacer(modifier = Modifier.width(50.dp))  
                },
                
                actions = {
                val context = LocalContext.current
                    FilledTonalIconButton(onClick = {/* handle back */context.startActivity(Intent(context, SecondActivity::class.java)) },
                          modifier = Modifier.size(35.dp)) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings",
                            modifier = Modifier.size(17.dp) // Custom icon size
                            
                        )
                    }
                },
                       // Set elevation here (Material 3)
                /*
                colors = TopAppBarDefaults.topAppBarColors(
                   // containerColor = MaterialTheme.colorScheme.primaryContainer,
                   // titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                */
            )
        },
        
        bottomBar = {
            ShortNavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomNavItems.forEach { screen ->
                    ShortNavigationBarItem(
                        icon = { 
                            Icon(
                                if (currentDestination?.hierarchy?.any { it.route == screen.route } == true) 
                                    screen.selectedIcon 
                                else 
                                    screen.unselectedIcon,
                                contentDescription = screen.label
                            ) 
                        },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                // Pop up to the start destination to avoid building up a large stack
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // This NavHost manages the actual screen swapping
        NavHost(
            navController = navController, 
            startDestination = Screen.Present.route, 
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Present.route) { PresentScreen() }
            composable(Screen.Past.route) { PastScreen() }
            composable(Screen.Future.route) { FutureScreen() }
        }
    }
}