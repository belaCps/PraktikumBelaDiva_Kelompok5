package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Stateless: menerima nilai dari parent dan melapor lewat onValueChange.
// Dipakai untuk semua kolom isian di form.
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    pesanError: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        isError = pesanError != null,
        supportingText = pesanError?.let { { Text(it) } },
        modifier = modifier.fillMaxWidth()
    )
}
