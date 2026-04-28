package com.adso.senaaccess

// Importaciones necesarias para UI en Compose
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import com.adso.senaaccess.ui.theme.*

@Composable
fun Register() {


    // ESTADOS DE LOS CAMPOS

    var identificacion by remember { mutableStateOf("") }
    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var ficha by remember { mutableStateOf("") }
    var programa by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }


    // CONTENEDOR PRINCIPAL

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {

        // Tarjeta que contiene por completo
        Card(
            colors = CardDefaults.cardColors(
                containerColor = SurfaceDark
            ),
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            shape = RoundedCornerShape(20.dp)
        ) {


            // COLUMNA PRINCIPAL CON SCROLL

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()) // permite scroll si no cabe
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                // LOGO (ARRIBA)

                Image(
                    painter = painterResource(id = R.drawable.logo_sena),
                    contentDescription = "Logo SENA",
                    modifier = Modifier.size(70.dp)
                )

                Text(
                    text = "SenaAccess",
                    color = GreenSenaDark,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(16.dp))


                // CAMPOS DEL FORMULARIO


                FormFields(
                    identificacion, { identificacion = it },
                    nombres, { nombres = it },
                    apellidos, { apellidos = it },
                    correo, { correo = it },
                    ficha, { ficha = it },
                    programa, { programa = it },
                    password, { password = it },
                    confirmPassword, { confirmPassword = it }
                )

                Spacer(modifier = Modifier.height(20.dp))


                // BOTÓN CREAR CUENTA

                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GreenSena,
                        contentColor = TextOnGreen
                    )
                ) {
                    Text("Crear cuenta")
                }

                Spacer(modifier = Modifier.height(10.dp))


                // BOTÓN VOLVER

                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = GreenSenaDark
                    ),
                    border = BorderStroke(1.dp, GreenSenaDark)
                ) {
                    Text("Volver al login")
                }
            }
        }
    }
}



// 🧩 CAMPOS REUTILIZABLES

@Composable
fun FormFields(
    identificacion: String, onIdentificacion: (String) -> Unit,
    nombres: String, onNombres: (String) -> Unit,
    apellidos: String, onApellidos: (String) -> Unit,
    correo: String, onCorreo: (String) -> Unit,
    ficha: String, onFicha: (String) -> Unit,
    programa: String, onPrograma: (String) -> Unit,
    password: String, onPassword: (String) -> Unit,
    confirmPassword: String, onConfirmPassword: (String) -> Unit
) {

    // Cada campo reutiliza el mismo componente
    CustomTextField("Número de identificación", identificacion, onIdentificacion)
    CustomTextField("Nombres", nombres, onNombres)
    CustomTextField("Apellidos", apellidos, onApellidos)
    CustomTextField("Correo institucional", correo, onCorreo)
    CustomTextField("Número de ficha", ficha, onFicha)
    CustomTextField("Programa", programa, onPrograma)
    CustomTextField("Contraseña", password, onPassword)
    CustomTextField("Confirmar contraseña", confirmPassword, onConfirmPassword)
}



// INPUT PERSONALIZADO

@Composable
fun CustomTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = TextGray) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp), // separación entre campos
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = GreenSena,
            unfocusedBorderColor = SoftGray,
            focusedLabelColor = GreenSena,
            unfocusedLabelColor = TextGray,
            cursorColor = GreenAccent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}