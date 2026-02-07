package com.example.moonoclone.ui.category

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditCategoryScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    viewModel: CategoryViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var selectedIcon by remember { mutableStateOf("🍔") }
    var selectedColor by remember { mutableStateOf(0xFFFFCC80.toInt()) }
    var type by remember { mutableStateOf("EXPENSE") }

    val icons = listOf("🍔", "🚌", "🛍️", "💰", "🏠", "✈️", "🎮", "🏥")
    val colors = listOf(
        0xFFFFCC80.toInt(), 0xFF90CAF9.toInt(), 0xFFF48FB1.toInt(), 
        0xFFA5D6A7.toInt(), 0xFFCE93D8.toInt(), 0xFF80CBC4.toInt()
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Category") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            
             // Type Selector
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = type == "EXPENSE",
                    onClick = { type = "EXPENSE" },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                ) {
                    Text("Expense")
                }
                SegmentedButton(
                    selected = type == "INCOME",
                    onClick = { type = "INCOME" },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                ) {
                    Text("Income")
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Category Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Icon", style = MaterialTheme.typography.titleSmall, modifier = Modifier.align(Alignment.Start))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(icons) { icon ->
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(if (selectedIcon == icon) MaterialTheme.colorScheme.primaryContainer else Color.Transparent, CircleShape)
                            .border(1.dp, if (selectedIcon == icon) MaterialTheme.colorScheme.primary else Color.Transparent, CircleShape)
                            .clickable { selectedIcon = icon },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = icon, style = MaterialTheme.typography.displaySmall)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Color", style = MaterialTheme.typography.titleSmall, modifier = Modifier.align(Alignment.Start))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(colors) { color ->
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color(color), CircleShape)
                            .border(2.dp, if (selectedColor == color) Color.Black else Color.Transparent, CircleShape)
                            .clickable { selectedColor = color }
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (name.isNotEmpty()) {
                        viewModel.saveCategory(name, selectedIcon, selectedColor, type)
                        onSaveClick()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Save Category", color = Color.White)
            }
        }
    }
}
