package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import com.example.myapplication.data.User

class RegisterViewModel : ViewModel() {

    var nombre = ""
    var fecha = ""
    var email = ""
    var telefono = ""
    var usuario = ""
    var password = ""
    var confirmarPassword = ""
    var aceptarTerminos = false

    private val _mensaje = MutableLiveData("")
    val mensaje: LiveData<String> = _mensaje

    private val _user = MutableLiveData<User?>(null)
    val user: LiveData<User?> = _user

    fun registrar(): Boolean {

        if (nombre.isBlank()) {
            _mensaje.value = "Introduce tu nombre completo"
            return false
        }

        if (fecha.isBlank()) {
            _mensaje.value = "Introduce tu fecha de nacimiento"
            return false
        }

        if (!email.contains("@") || !email.contains(".")) {
            _mensaje.value = "Introduce un email válido"
            return false
        }

        if (telefono.length != 9 || !telefono.all { it.isDigit() }) {
            _mensaje.value = "El teléfono debe tener 9 números"
            return false
        }

        if (usuario.isBlank()) {
            _mensaje.value = "Introduce un nombre de usuario"
            return false
        }

        if (password.length < 8) {
            _mensaje.value = "La contraseña debe tener 8 caracteres"
            return false
        }

        if (password != confirmarPassword) {
            _mensaje.value = "Las contraseñas no coinciden"
            return false
        }

        if (!aceptarTerminos) {
            _mensaje.value = "Debes aceptar los términos"
            return false
        }

        _user.value = User(
            nombre,
            fecha,
            email,
            telefono,
            usuario,
            password
        )

        _mensaje.value = "Registro correcto"
        return true
    }
}