package com.adso.senaaccess

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.adso.senaaccess.ui.theme.AppTheme
import androidx.compose.runtime.saveable.rememberSaveable

// Control de pantallas
enum class AppScreen { HOME, AUTH, DASHBOARD }

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalFoundationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppTheme {

                // 🔥 IMPORTANTE: usar rememberSaveable
                var currentScreen by rememberSaveable { mutableStateOf(AppScreen.HOME) }
                var initialAuthPage by rememberSaveable { mutableIntStateOf(0) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    when (currentScreen) {

                        // PANTALLA INICIAL
                        AppScreen.HOME -> {
                            Home(
                                onNavigateToLogin = {
                                    initialAuthPage = 0
                                    currentScreen = AppScreen.AUTH
                                },
                                onNavigateToRegister = {
                                    initialAuthPage = 1
                                    currentScreen = AppScreen.AUTH
                                }
                            )
                        }

                        // LOGIN + REGISTER
                        AppScreen.AUTH -> {

                            val pagerState = rememberPagerState(
                                initialPage = initialAuthPage,
                                pageCount = { 2 }
                            )

                            // 🔥 Guarda automáticamente la pestaña actual
                            LaunchedEffect(pagerState.currentPage) {
                                initialAuthPage = pagerState.currentPage
                            }

                            Scaffold(
                                modifier = Modifier.fillMaxSize(),
                                bottomBar = {
                                    AuthTabBar(pagerState = pagerState)
                                }
                            ) { paddingValues ->

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(paddingValues)
                                ) {

                                    HorizontalPager(
                                        state = pagerState,
                                        modifier = Modifier.weight(1f)
                                    ) { page ->

                                        when (page) {

                                            0 -> LoginTab(
                                                onLoginSuccess = {
                                                    currentScreen = AppScreen.DASHBOARD
                                                }
                                            )

                                            1 -> Register()
                                        }
                                    }
                                }
                            }
                        }

                        // DASHBOARD
                        AppScreen.DASHBOARD -> {
                            DashboardScreen()
                        }
                    }
                }
            }
        }
    }
}