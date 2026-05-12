package com.example.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.window.core.layout.WindowWidthSizeClass
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import com.example.lab4.ui.theme.Lab4MobileTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4MobileTheme {
                val windowSize = calculateWindowSizeClass(this)
                CityApp(windowSize.widthSizeClass)
            }
        }
    }
}
val placesList = listOf(
    Place(1, R.string.place1_name, R.string.place1_address, R.string.place1_desc, R.drawable.place1_img, BottomNavItem.PARKS.route),
    Place(2, R.string.place2_name, R.string.place2_address, R.string.place2_desc, R.drawable.place2_img,BottomNavItem.COFFEE.route),
    Place(3, R.string.place3_name, R.string.place3_address, R.string.place3_desc, R.drawable.place3_img,BottomNavItem.PARKS.route),
    Place(4, R.string.place4_name, R.string.place4_address, R.string.place4_desc, R.drawable.place4_img,BottomNavItem.RESTAURANTS.route),
    Place(5, R.string.place5_name, R.string.place5_address, R.string.place5_desc, R.drawable.place5_img,BottomNavItem.PARKS.route)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityApp(windowSizeClass: androidx.compose.material3.windowsizeclass.WindowWidthSizeClass) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val windowSizeClass = null
    val isExpanded = windowSizeClass == WindowWidthSizeClass.EXPANDED


    if (isExpanded) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet {  }
            }
        ) {
            MainScaffold(isTablet = true)
        }
    } else {

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    DrawerContent(navController, scope, drawerState)
                }
            }
        ) {
            MainScaffold(isTablet = false)
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(stringResource(R.string.city_menu), modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                HorizontalDivider()

                DrawerItem.entries.forEach { item ->
                    NavigationDrawerItem(
                        label = { Text(stringResource(item.titleRes)) },
                        selected = false,
                        icon = { Icon(item.icon, contentDescription = null) },
                        onClick = {
                            navController.navigate(item.route) {

                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }

                                launchSingleTop = true

                                restoreState = true
                            }
                            scope.launch { drawerState.close() }
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.title_str)) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Меню")
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    BottomNavItem.entries.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = stringResource(item.titleRes)) },
                            label = { Text(stringResource(item.titleRes)) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = BottomNavItem.COFFEE.route,
                modifier = Modifier.padding(innerPadding)
            ) {

                val categories = listOf(BottomNavItem.COFFEE, BottomNavItem.RESTAURANTS, BottomNavItem.PARKS)
                categories.forEach { item ->
                    composable(item.route) {
                        RecommendationScreen(
                            categoryRoute = item.route,
                            allPlaces = placesList,
                            onPlaceClick = { placeId ->
                                navController.navigate("details/$placeId")
                            }
                        )
                    }
                }

                composable(
                    route = "details/{placeId}",
                    arguments = listOf(navArgument("placeId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("placeId")
                    val place = placesList.find { it.id == id }
                    PlaceDetailScreen(place, onBack = { navController.popBackStack() })
                }

                composable(DrawerItem.ABOUT.route) { AboutScreen() }
                composable(DrawerItem.SETTINGS.route) { SettingsScreen() }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(isTablet: Boolean) {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.title_str)) },
                navigationIcon = {
                    if (!isTablet) {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Menu, contentDescription = null)
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (!isTablet) {
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    BottomNavItem.entries.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = stringResource(item.titleRes)) },
                            label = { Text(stringResource(item.titleRes)) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.COFFEE.route,
            modifier = Modifier.padding(padding)
        ) {
            BottomNavItem.entries.forEach { item ->
                composable(item.route) {
                    RecommendationScreen(item.route, placesList) { id ->
                        navController.navigate("details/$id")
                    }
                }
            }

            composable(
                "details/{placeId}",
                arguments = listOf(navArgument("placeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("placeId")
                val place = placesList.find { it.id == id }
                PlaceDetailScreen(place) { navController.popBackStack() }
            }

            composable(DrawerItem.ABOUT.route) { AboutScreen() }
            composable(DrawerItem.SETTINGS.route) { SettingsScreen() }
        }
    }
}

@Composable
fun DrawerContent(
    navController: NavHostController,
    scope: CoroutineScope,
    drawerState: DrawerState?
) {
    Text(stringResource(R.string.city_menu), modifier = Modifier.padding(20.dp), style = MaterialTheme.typography.headlineSmall)
    HorizontalDivider()
    DrawerItem.entries.forEach { item ->
        NavigationDrawerItem(
            label = { Text(stringResource(item.titleRes)) },
            selected = false,
            icon = { Icon(item.icon, contentDescription = null) },
            onClick = {
                navController.navigate(item.route)

                scope.launch { drawerState?.close() }
            },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
    }
}