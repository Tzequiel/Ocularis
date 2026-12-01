package com.duoc.ocularis.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.ocularis.R
import com.duoc.ocularis.ui.theme.*
import com.duoc.ocularis.viewmodel.AppViewModel
import com.duoc.ocularis.viewmodel.SyncStatus

data class MockPaciente(
    val id: String,
    val name: String,
    val rut: String,
    val initials: String,
    val isSuccess: Boolean,
    val status: String,
    val examDetails: String,
    val examIcon: androidx.compose.ui.graphics.vector.ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    vm: AppViewModel = viewModel(),
    onNavigateToNuevaAtencion: () -> Unit,
    onNavigateToDetalle: (String) -> Unit
) {
    val pacientesDb by vm.pacientes.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var mostrarSoloPendientes by remember { mutableStateOf(true) }

    val isHighContrast by vm.isHighContrast.collectAsState()
    val textScale by vm.textScaleFactor.collectAsState()
    val isColorBlindMode by vm.isColorBlindMode.collectAsState()

    val primaryColor = when {
        isHighContrast -> Color.Yellow
        isColorBlindMode -> Color(0xFF0056B3)
        else -> DarkTeal
    }
    val secondaryColor = when {
        isHighContrast -> Color(0xFF333333)
        isColorBlindMode -> Color(0xFFD0E1F9)
        else -> LightCyan
    }
    val backgroundColor = when {
        isHighContrast -> Color.Black
        isColorBlindMode -> Color(0xFFF0F4F8)
        else -> BackgroundColor
    }
    val surfaceColor = when {
        isHighContrast -> Color(0xFF1E1E1E)
        isColorBlindMode -> Color.White
        else -> Color.White
    }
    val textColor = when {
        isHighContrast -> Color.White
        isColorBlindMode -> Color(0xFF0A192F)
        else -> DarkText
    }
    val grayColor = when {
        isHighContrast -> Color.LightGray
        isColorBlindMode -> Color(0xFF4A5568)
        else -> GrayText
    }

    val filteredPacientesDb = pacientesDb.filter { p ->
        val coincideBusqueda = searchQuery.isBlank() ||
            p.nombre.contains(searchQuery, ignoreCase = true) ||
            p.rut.contains(searchQuery, ignoreCase = true) ||
            p.ficha.contains(searchQuery, ignoreCase = true)

        val isSuccess = p.estado.contains("Completado", ignoreCase = true) ||
                          p.estado.contains("Validado", ignoreCase = true)
        val esPendienteOEnCurso = !isSuccess

        if (mostrarSoloPendientes) {
            coincideBusqueda && esPendienteOEnCurso
        } else {
            coincideBusqueda
        }
    }

    CompositionLocalProvider(
        LocalDensity provides Density(
            density = LocalDensity.current.density,
            fontScale = textScale
        )
    ) {
        OcularisTheme(
            highContrast = isHighContrast,
            colorBlindness = isColorBlindMode,
            textScale = textScale
        ) {
            Scaffold(
                topBar = { HomeTopBar(syncStatus = vm.syncStatus, primaryColor = primaryColor, grayColor = grayColor, surfaceColor = surfaceColor, textColor = textColor) },
                floatingActionButton = {
                    ExtendedFloatingActionButton(
                        text = { Text("Nueva Atención", color = Color.White, fontWeight = FontWeight.SemiBold) },
                        icon = { Icon(Icons.Default.Add, contentDescription = null, tint = Color.White) },
                        onClick = onNavigateToNuevaAtencion,
                        containerColor = primaryColor,
                        shape = RoundedCornerShape(16.dp)
                    )
                },
                containerColor = backgroundColor
            ) { paddingValues ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    item {
                        SearchAndFilterSection(
                            searchQuery = searchQuery,
                            onSearchQueryChange = { searchQuery = it },
                            primaryColor = primaryColor,
                            secondaryColor = secondaryColor,
                            surfaceColor = surfaceColor,
                            grayColor = grayColor,
                            textColor = textColor
                        )
                    }
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = mostrarSoloPendientes,
                                onClick = { mostrarSoloPendientes = true },
                                label = { Text("Agenda Pendiente") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = primaryColor,
                                    selectedLabelColor = Color.White
                                )
                            )
                            FilterChip(
                                selected = !mostrarSoloPendientes,
                                onClick = { mostrarSoloPendientes = false },
                                label = { Text("Todos (${pacientesDb.size})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = primaryColor,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (mostrarSoloPendientes) "Agenda y Atenciones del Día" else "Todos los Pacientes",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textColor,
                                    softWrap = true
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${filteredPacientesDb.size} en lista",
                                    fontSize = 12.sp,
                                    color = primaryColor,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    val pacientes = filteredPacientesDb.map { p ->
                        val initials = p.nombre.split(" ").let { parts ->
                            if (parts.size >= 2) "${parts[0].take(1)}${parts[1].take(1)}" else p.nombre.take(2)
                        }.uppercase()
                        val isSuccess = p.estado.contains("Completado", ignoreCase = true) || p.estado.contains("Validado", ignoreCase = true)
                        val icon = when {
                            p.ultimoExamen.contains("Fondo", ignoreCase = true) -> Icons.Default.CalendarToday
                            p.ultimoExamen.contains("Tonometría", ignoreCase = true) -> Icons.Default.Visibility
                            else -> Icons.Default.Science
                        }
                        MockPaciente(
                            id = p.ficha,
                            name = p.nombre,
                            rut = p.rut,
                            initials = initials,
                            isSuccess = isSuccess,
                            status = p.estado,
                            examDetails = "${p.ultimoExamen} (${p.fechaUltimoExamen})",
                            examIcon = icon
                        )
                    }

                    items(pacientes, key = { it.id }) { paciente ->
                        PatientCard(paciente = paciente, onNavigateToDetalle = onNavigateToDetalle, primaryColor = primaryColor, secondaryColor = secondaryColor, surfaceColor = surfaceColor, textColor = textColor, grayColor = grayColor)
                    }

                    item {
                        StatsCard(primaryColor = primaryColor, secondaryColor = secondaryColor, surfaceColor = surfaceColor, textColor = textColor, grayColor = grayColor)
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(syncStatus: SyncStatus = SyncStatus.SINCRONIZADO, primaryColor: Color, grayColor: Color, surfaceColor: Color, textColor: Color) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = "Agenda",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor
                )
                Text(
                    text = "Ocularis Oftalmología",
                    fontSize = 12.sp,
                    color = grayColor
                )
            }
        },
        actions = {
            com.duoc.ocularis.ui.components.SyncIndicator(status = syncStatus)
            Spacer(modifier = Modifier.width(8.dp))
            Image(
                painter = painterResource(id = R.drawable.isotipo),
                contentDescription = "Isotipo",
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = surfaceColor)
    )
}

@Composable
fun SearchAndFilterSection(searchQuery: String, onSearchQueryChange: (String) -> Unit, primaryColor: Color, secondaryColor: Color, surfaceColor: Color, grayColor: Color, textColor: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(surfaceColor)
            .padding(20.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text("Buscar paciente por nombre o RUT...", color = grayColor, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = primaryColor) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = secondaryColor,
                focusedContainerColor = surfaceColor,
                unfocusedContainerColor = surfaceColor,
                focusedTextColor = textColor,
                unfocusedTextColor = textColor
            ),
            singleLine = true
        )
    }
}

@Composable
fun PatientCard(paciente: MockPaciente, onNavigateToDetalle: (String) -> Unit, primaryColor: Color, secondaryColor: Color, surfaceColor: Color, textColor: Color, grayColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .clickable { onNavigateToDetalle(paciente.id) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = surfaceColor),
        border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.2f))
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(6.dp).fillMaxHeight().defaultMinSize(minHeight = 120.dp).background(if (paciente.isSuccess) secondaryColor else LightPink))
            Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(modifier = Modifier.weight(1f)) {
                        Surface(shape = CircleShape, color = secondaryColor, modifier = Modifier.size(44.dp)) {
                            Box(contentAlignment = Alignment.Center) { Text(paciente.initials, color = primaryColor, fontWeight = FontWeight.Bold, fontSize = 16.sp) }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(paciente.name, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = textColor, softWrap = true)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("RUT:\n${paciente.rut}", fontSize = 12.sp, color = grayColor, lineHeight = 16.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(paciente.id, fontSize = 12.sp, color = primaryColor, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    val shortStatus = when {
                        paciente.status.contains("Completado", ignoreCase = true) || paciente.status.contains("Validado", ignoreCase = true) -> "Al día"
                        else -> "Pendiente"
                    }
                    Surface(shape = RoundedCornerShape(50), color = if (paciente.isSuccess) secondaryColor else LightPink) {
                        Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = if (paciente.isSuccess) Icons.Default.CheckCircleOutline else Icons.Default.MoreHoriz, contentDescription = null, tint = if (paciente.isSuccess) primaryColor else DarkPinkText, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = shortStatus, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = if (paciente.isSuccess) primaryColor else DarkPinkText, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Surface(shape = RoundedCornerShape(12.dp), color = secondaryColor.copy(alpha = 0.3f), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(paciente.examIcon, contentDescription = null, tint = primaryColor, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(paciente.examDetails, fontSize = 13.sp, color = textColor, fontWeight = FontWeight.Medium, softWrap = true)
                        }
                        Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = primaryColor)
                    }
                }
            }
        }
    }
}

@Composable
fun StatsCard(primaryColor: Color, secondaryColor: Color, surfaceColor: Color, textColor: Color, grayColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(20.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = secondaryColor),
        border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.3f))
    ) {
        Row(modifier = Modifier.padding(20.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Surface(shape = RoundedCornerShape(12.dp), color = primaryColor, modifier = Modifier.size(48.dp)) {
                    Icon(Icons.Default.SsidChart, contentDescription = null, tint = Color.White, modifier = Modifier.padding(12.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Tasa de Exámenes Hoy", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = textColor, softWrap = true)
                    Text("Base de Datos Sincronizada", fontSize = 12.sp, color = grayColor, softWrap = true)
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Surface(shape = CircleShape, color = Color.Transparent, border = BorderStroke(4.dp, primaryColor), modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) { Text("100%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = primaryColor) }
            }
        }
    }
}
