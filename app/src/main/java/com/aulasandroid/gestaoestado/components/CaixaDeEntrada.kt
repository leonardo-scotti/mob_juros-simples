package com.aulasandroid.gestaoestado.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun CaixaDeEntrada(
    modifier: Modifier = Modifier,
    label: String,
    placeholder: String,
    keyboardType: KeyboardType,
    value: String,
    atualizarValor: (String) -> Unit,
    corTema: Color
) {
    OutlinedTextField(
        value = value,
        onValueChange = { atualizarValor(it) },
        modifier = modifier,
        label = { Text(text = label) },
        placeholder = { Text(text = placeholder) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = corTema,
            unfocusedBorderColor = corTema
        ),
        shape = CircleShape,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
    )
}