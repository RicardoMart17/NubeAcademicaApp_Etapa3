package com.uvm.nubeacademica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.uvm.nubeacademica.ui.ActividadScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Para pruebas académicas se usa autenticación anónima.
        // En producción se recomienda correo/contraseña o SSO institucional.
        Firebase.auth.signInAnonymously()

        setContent {
            ActividadScreen()
        }
    }
}
