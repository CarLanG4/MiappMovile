package com.example.registroapp

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(modifier: Modifier = Modifier) {
    var nombreCompleto by remember { mutableStateOf("") }
    var correoElectronico by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") }
    var sede by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    var errores by remember { mutableStateOf(listOf<String>()) }
    var registroExitoso by remember { mutableStateOf(false) }

    val sedes = listOf(
        "Sede Norte",
        "Sede Sur",
        "Sede Centro",
        "Sede Este",
        "Sede Oeste"
    )

    fun validarFormulario(): List<String> {
        val nuevosErrores = mutableListOf<String>()

        if (nombreCompleto.isBlank()) {
            nuevosErrores.add("El nombre completo es obligatorio")
        }
        if (correoElectronico.isBlank()) {
            nuevosErrores.add("El correo electrónico es obligatorio")
        }
        if (contrasena.isBlank()) {
            nuevosErrores.add("La contraseña es obligatoria")
        }
        if (confirmarContrasena.isBlank()) {
            nuevosErrores.add("Debe confirmar la contraseña")
        }
        if (sede.isBlank()) {
            nuevosErrores.add("La sede es obligatoria")
        }

        if (contrasena.isNotBlank() && confirmarContrasena.isNotBlank() &&
            contrasena != confirmarContrasena) {
            nuevosErrores.add("Las contraseñas no coinciden")
        }

        return nuevosErrores
    }

    fun manejarRegistro() {
        val erroresValidacion = validarFormulario()

        if (erroresValidacion.isNotEmpty()) {
            errores = erroresValidacion
            registroExitoso = false
        } else {
            errores = emptyList()
            registroExitoso = true
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD),
                        Color(0xFFE8EAF6)
                    )
                )
            )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {

                // Header con Logo
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF1976D2),
                                    Color(0xFF3F51B5)
                                )
                            )
                        )
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Logo",
                                tint = Color(0xFF1976D2),
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "RegistroApp",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )


                        Text(
                            text = "Crea tu cuenta",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }

                // Formulario
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    // Nombre Completo
                    OutlinedTextField(
                        value = nombreCompleto,
                        onValueChange = {
                            nombreCompleto = it
                            if (errores.isNotEmpty()) {
                                errores = emptyList()
                                registroExitoso = false
                            }
                        },
                        label = { Text("Nombre Completo") },
                        leadingIcon = {
                            Icon(Icons.Default.Person, contentDescription = null)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Correo Electrónico
                    OutlinedTextField(
                        value = correoElectronico,
                        onValueChange = {
                            correoElectronico = it
                            if (errores.isNotEmpty()) {
                                errores = emptyList()
                                registroExitoso = false
                            }
                        },
                        label = { Text("Correo Electrónico") },
                        leadingIcon = {
                            Icon(Icons.Default.Email, contentDescription = null)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Contraseña
                    OutlinedTextField(
                        value = contrasena,
                        onValueChange = {
                            contrasena = it
                            if (errores.isNotEmpty()) {
                                errores = emptyList()
                                registroExitoso = false
                            }
                        },
                        label = { Text("Contraseña") },
                        leadingIcon = {
                            Icon(Icons.Default.Lock, contentDescription = null)
                        },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Confirmar Contraseña
                    OutlinedTextField(
                        value = confirmarContrasena,
                        onValueChange = {
                            confirmarContrasena = it
                            if (errores.isNotEmpty()) {
                                errores = emptyList()
                                registroExitoso = false
                            }
                        },
                        label = { Text("Confirmar Contraseña") },
                        leadingIcon = {
                            Icon(Icons.Default.Lock, contentDescription = null)
                        },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Sede (Dropdown)
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = sede,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Sede") },
                            leadingIcon = {
                                Icon(Icons.Default.LocationOn, contentDescription = null)
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            sedes.forEach { opcionSede ->
                                DropdownMenuItem(
                                    text = { Text(opcionSede) },
                                    onClick = {
                                        sede = opcionSede
                                        expanded = false
                                        if (errores.isNotEmpty()) {
                                            errores = emptyList()
                                            registroExitoso = false
                                        }
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Botón Registrar
                    Button(
                        onClick = { manejarRegistro() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1976D2)
                        )
                    ) {
                        Text(
                            text = "Registrar",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Mostrar Errores
                    if (errores.isNotEmpty()) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFFEBEE)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = Color(0xFFD32F2F),
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = "Por favor, corrige los siguientes errores:",
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFFD32F2F)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        errores.forEach { error ->
                                            Text(
                                                text = "• $error",
                                                fontSize = 14.sp,
                                                color = Color(0xFFD32F2F)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Mostrar Datos Registrados
                    if (registroExitoso) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFE8F5E8)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = Color(0xFF388E3C),
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = "¡Registro exitoso! Datos ingresados:",
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF388E3C)
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))

                                        Card(
                                            colors = CardDefaults.cardColors(
                                                containerColor = Color.White
                                            )
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(
                                                        text = "Nombre:",
                                                        fontWeight = FontWeight.Medium,
                                                        color = Color.Gray
                                                    )
                                                    Text(
                                                        text = nombreCompleto,
                                                        textAlign = TextAlign.End
                                                    )
                                                }
                                                Divider()
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(
                                                        text = "Correo:",
                                                        fontWeight = FontWeight.Medium,
                                                        color = Color.Gray
                                                    )
                                                    Text(
                                                        text = correoElectronico,
                                                        textAlign = TextAlign.End
                                                    )
                                                }
                                                Divider()
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(
                                                        text = "Sede:",
                                                        fontWeight = FontWeight.Medium,
                                                        color = Color.Gray
                                                    )
                                                    Text(
                                                        text = sede,
                                                        textAlign = TextAlign.End
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}