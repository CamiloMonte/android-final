package com.adso.senaaccess

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adso.senaaccess.ui.theme.DarkBg
import com.adso.senaaccess.ui.theme.NeonGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {

    // Detecta orientación del dispositivo
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.screenWidthDp > configuration.screenHeightDp

    Scaffold(
        containerColor = DarkBg,

        // Barra superior
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_sena),
                            contentDescription = "Logo",
                            modifier = Modifier.size(45.dp),
                            colorFilter = ColorFilter.tint(NeonGreen)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = null, tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },

        // Barra inferior
        bottomBar = {
            DashboardBottomNavigation()
        }

    ) { padding ->

        // Contenedor principal con scroll
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Botón flotante superior
            IconButton(
                onClick = { },
                modifier = Modifier
                    .size(50.dp)
                    .border(2.dp, NeonGreen, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.CloudSync,
                    contentDescription = null,
                    tint = NeonGreen
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Layout responsive según orientación
            if (isLandscape) {

                // Modo horizontal: usar Row con weight para evitar que se oculten elementos
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    ProfileCard(
                        modifier = Modifier.weight(1f)
                    )

                    ActionsColumn(
                        modifier = Modifier.weight(1f)
                    )
                }

            } else {

                // Modo vertical
                ProfileCard(
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                ActionsColumn(
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Botón cerrar sesión
            TextButton(onClick = { }) {
                Text(
                    text = "CERRAR SESIÓN",
                    color = NeonGreen,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}


// Tarjeta de perfil reutilizable
@Composable
fun ProfileCard(modifier: Modifier = Modifier) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, NeonGreen)
    ) {

        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Imagen de perfil
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .border(3.dp, NeonGreen, CircleShape)
                    .clip(CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.LightGray,
                    modifier = Modifier.size(70.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "LAURA MEDINA",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }
}


// Columna de acciones (botones)
@Composable
fun ActionsColumn(modifier: Modifier = Modifier) {

    Column(modifier = modifier) {

        ActionOutlineButton("REGISTRO DE ACCESO", Icons.Default.VpnKey)
        Spacer(modifier = Modifier.height(12.dp))

        ActionOutlineButton("REPORTE DE NOVEDADES", Icons.Default.WarningAmber)
        Spacer(modifier = Modifier.height(12.dp))

        ActionOutlineButton("REPORTE AL INSTRUCTOR", Icons.Default.AssignmentInd)
    }
}


// Botón personalizado reutilizable
@Composable
fun ActionOutlineButton(text: String, icon: ImageVector) {

    OutlinedButton(
        onClick = { },
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, NeonGreen)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(icon, contentDescription = null, tint = NeonGreen)

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = text,
                color = NeonGreen,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// Barra de navegación inferior
@Composable
fun DashboardBottomNavigation() {

    NavigationBar(
        containerColor = DarkBg,
        tonalElevation = 0.dp
    ) {

        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Badge, contentDescription = null) },
            label = { Text("Registro") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = NeonGreen,
                selectedTextColor = NeonGreen,
                indicatorColor = Color.Transparent
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Perfil") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.History, contentDescription = null) },
            label = { Text("Historial") }
        )
    }
}