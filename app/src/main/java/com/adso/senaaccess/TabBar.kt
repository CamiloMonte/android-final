package com.adso.senaaccess

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.adso.senaaccess.ui.theme.*

// 🔹 Modelo de tabs
data class AuthTab(val label: String, val iconRes: Int)


// 🔹 TABBAR (EL TUYO)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AuthTabBar(pagerState: PagerState) {

    val scope = rememberCoroutineScope()

    val tabs = listOf(
        AuthTab("Ingresar", R.drawable.ic_login_buttom),
        AuthTab("Registro", R.drawable.ic_register)
    )

    NavigationBar(
        containerColor = DarkBg,
        tonalElevation = 0.dp
    ) {
        tabs.forEachIndexed { index, tab ->

            val isSelected = pagerState.currentPage == index

            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(index)
                    }
                },
                label = {
                    Text(
                        text = tab.label,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) NeonGreen else Color.Gray
                    )
                },
                icon = {
                    Icon(
                        painter = painterResource(id = tab.iconRes),
                        contentDescription = tab.label,
                        modifier = Modifier.size(24.dp)
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Black,
                    indicatorColor = NeonGreen,
                    selectedTextColor = NeonGreen,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}


// 🔹 PANTALLA QUE USA EL TABBAR (IMPORTANTE)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AuthScreen(onNavigateToDashboard: () -> Unit) {

    val pagerState = rememberPagerState(pageCount = { 2 })

    Column(modifier = Modifier.fillMaxSize()) {

        // 🔽 CONTENIDO
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->

            when (page) {
                0 -> LoginTab(
                    onLoginSuccess = onNavigateToDashboard // 👈 conecta con MainActivity
                )
                1 -> Register()
            }
        }

        // 🔽 TABBAR
        AuthTabBar(pagerState)
    }
}