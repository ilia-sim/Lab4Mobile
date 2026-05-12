package com.example.lab4

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource

enum class BottomNavItem(
    @StringRes val titleRes: Int,
    val icon: ImageVector,
    val route: String
) {
    COFFEE(R.string.route1_title, Icons.Default.Face, "coffee"),
    RESTAURANTS(R.string.route2_title, Icons.Default.Star, "rest"),
    PARKS(R.string.route3_title, Icons.Default.Place, "parks")
}

enum class DrawerItem(
    @StringRes val titleRes: Int,
    val icon: ImageVector,
    val route: String
) {
    ABOUT(R.string.route4_title, Icons.Default.Info, "about"),
    SETTINGS(R.string.settings_title, Icons.Default.Settings, "settings")
}