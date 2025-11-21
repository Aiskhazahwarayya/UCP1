package com.example.ucp1.view

import androidx.compose.material3.AlertDialog
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.input.pointer.PointerIcon.Companion.Text
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.semantics.SemanticsProperties.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons

import androidx.compose.ui.text.input.KeyboardType.Companion.Text
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormBuku(
    modifier: Modifier = Modifier,
    onSubmitClick: () -> Unit
) {
    var textJudul by remember { mutableStateOf("") }
    var textKB by remember { mutableStateOf("") }
    var textJenis by remember { mutableStateOf("") }
    var textLokasiRak by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }



    val KondisiList = listOf("Baik","Rusak Ringan", "Rusak Berat")

    val listJenis = listOf("Fiksi", "Non-Fiksi", "Pelajran","Komik")
    var expanded by remember { mutableStateOf(false) }
    var selectedJenis by remember { mutableStateOf("Belum dipilih") }

    val backgroundLavender = Color(0xFFF3E5F5)
    val purpleButton = Color(0xFF7C3AED)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundLavender)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFD1B3FF), Color(0xFFB388FF))
                    )
                ),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Formulir Buku",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                modifier = Modifier
                    .padding(start = 20.dp, top = 16.dp)
            )
        }
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Judul Buku",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    OutlinedTextField(
                        value = textJudul,
                        onValueChange = { textJudul = it },
                        placeholder = { Text("Isikan Judul Buku") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "Kondisi Buku",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    KondisiList.forEach { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (textKB == item),
                                    onClick = { textKB = item }
                                )
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (textKB == item),
                                onClick = { textKB = item }
                            )
                            Text(text = item)
                        }
                    }
                    Text("Jenis", fontSize = 17.sp, color = Color.Black)
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = selectedJenis,
                            onValueChange = {},
                            label = { Text("Jenis Buku")},
                            readOnly = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            listJenis.forEach { jenis ->
                                DropdownMenuItem(
                                    text = { Text(jenis) },
                                    onClick = {
                                        selectedJenis = jenis
                                        textJenis = jenis
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                    Text(
                        text = "LokasiRak",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    OutlinedTextField(
                        value = textLokasiRak,
                        onValueChange = { textLokasiRak = it },
                        placeholder = { Text("Lokasi Rak") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                    )
                    Spacer(modifier= Modifier.height(16.dp))

                    Button(
                        onClick = { showDialog = true },
                        enabled = textJudul.isNotEmpty() &&
                                textKB.isNotEmpty() &&
                                textJenis.isNotEmpty() &&
                                textLokasiRak.isNotEmpty(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(25.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = purpleButton)
                    ) {
                        Text(
                            text = "Submit",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                showDialog = false
                                onSubmitClick()

                            }
                        ) {
                            Text("Tutup", color = purpleButton)
                        }
                    },
                    title = { Text("Data Pendaftaran") },
                    text = {
                        Column {
                            Text("Judul Buku: $textJudul")
                            Text("Kondisi Buku: $textKB")
                            Text("Jenis Buku: $textJenis")
                            Text("Lokasi Rak: $textLokasiRak")
                        }
                    }
                )
            }
        }
    }
}