package com.example.myapplication.ui.expanded

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.components.RegisterForm
import com.example.myapplication.viewmodel.RegisterViewModel

@Composable
fun ExpandedView(
    viewModel: RegisterViewModel,
    onRegister: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(0.8f)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.primary)
                .padding(35.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "FITZONE",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "ENTRENA. SUPÉRATE.",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Tu mejor versión empieza hoy.",
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Column(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(35.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Crear cuenta",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            RegisterForm(
                viewModel = viewModel,
                wide = true,
                onRegister = onRegister
            )
        }
    }
}