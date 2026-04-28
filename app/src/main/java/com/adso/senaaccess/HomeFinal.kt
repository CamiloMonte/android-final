package com.adso.senaaccess

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Importa tus colores
import com.adso.senaaccess.ui.theme.DarkBg
import com.adso.senaaccess.ui.theme.NeonGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    // Scaffold es la estructura ideal para pantallas que tienen barra superior e inferior
    Scaffold(
        containerColor = DarkBg,
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_sena), // Tu logo del SENA
                            contentDescription = "SENA Logo",
                            modifier = Modifier.size(45.dp),
                            colorFilter = ColorFilter.tint(NeonGreen)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { /* Abrir menú lateral */ }) {
                        Icon(imageVector = Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Ver notificaciones */ }) {
                        Icon(imageVector = Icons.Default.Notifications, contentDescription = "Notificaciones", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            DashboardBottomNavigation()
        }
    ) { paddingValues ->
        // Contenido principal de la pantalla
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Icono flotante superior izquierdo (Nube)
            IconButton(
                onClick = { /* Acción de la nube */ },
                modifier = Modifier
                    .padding(16.dp)
                    .size(50.dp)
                    .border(2.dp, NeonGreen, CircleShape)
                    .background(Color.Transparent)
            ) {
                Icon(
                    imageVector = Icons.Default.CloudSync,
                    contentDescription = "Sincronizar",
                    tint = NeonGreen,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Tarjeta Central (Perfil y Botones)
            Card(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 32.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent), // Fondo transparente
                border = BorderStroke(1.dp, NeonGreen.copy(alpha = 0.6f)) // Borde verde sutil
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp, horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Foto de Perfil
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .border(3.dp, NeonGreen, CircleShape) // Borde neón brillante
                            .padding(6.dp) // Espacio entre el borde y la foto
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Foto de perfil",
                            modifier = Modifier.size(80.dp),
                            tint = Color.LightGray
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Nombre del usuario
                    Text(
                        text = "LAURA MEDINA",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Botones de acción
                    ActionOutlineButton(text = "REGISTRO DE ACCESO", icon = Icons.Default.VpnKey)
                    Spacer(modifier = Modifier.height(16.dp))
                    ActionOutlineButton(text = "REPORTE DE NOVEDADES", icon = Icons.Default.WarningAmber)
                    Spacer(modifier = Modifier.height(16.dp))
                    ActionOutlineButton(text = "REPORTE AL INSTRUCTOR", icon = Icons.Default.AssignmentInd)

                    Spacer(modifier = Modifier.height(32.dp))

                    // Botón Cerrar Sesión
                    TextButton(onClick = { /* Volver al login */ }) {
                        Text(
                            text = "CERRAR SESION",
                            color = NeonGreen,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

// Componente reutilizable para los botones de la tarjeta
@Composable
fun ActionOutlineButton(text: String, icon: ImageVector) {
    OutlinedButton(
        onClick = { /* Acción del botón */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, NeonGreen),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = NeonGreen)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start // Alinea ícono a la izquierda
        ) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = text, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}

// Componente para la barra de navegación inferior
@Composable
fun DashboardBottomNavigation() {
    NavigationBar(
        containerColor = DarkBg,
        tonalElevation = 0.dp,
        modifier = Modifier.border(width = 1.dp, color = Color.DarkGray.copy(alpha = 0.3f)) // Borde sutil superior
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Badge, contentDescription = "Registro") },
            label = { Text("Registro de\nacceso", fontSize = 10.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center) },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = NeonGreen,
                selectedTextColor = NeonGreen,
                indicatorColor = Color.Transparent // Quita la píldora de fondo por defecto
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil", fontSize = 10.sp) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.History, contentDescription = "Historial") },
            label = { Text("Historial de\nacceso", fontSize = 10.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )
    }
}