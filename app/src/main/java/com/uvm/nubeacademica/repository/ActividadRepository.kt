package com.uvm.nubeacademica.repository

import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.uvm.nubeacademica.model.Actividad

class ActividadRepository {
    private val db = Firebase.firestore
    private val uid: String
        get() = Firebase.auth.currentUser?.uid ?: "demo"

    private fun ref() = db.collection("usuarios")
        .document(uid)
        .collection("actividades")

    fun agregar(actividad: Actividad) {
        ref().add(actividad.copy(id = ""))
    }

    fun escucharCambios(onData: (List<Actividad>) -> Unit, onError: (String) -> Unit) {
        ref().addSnapshotListener { value, error ->
            if (error != null) {
                onError(error.message ?: "Error al consultar datos")
                return@addSnapshotListener
            }
            val lista = value?.documents?.mapNotNull { doc ->
                doc.toObject(Actividad::class.java)?.copy(id = doc.id)
            } ?: emptyList()
            onData(lista)
        }
    }

    fun actualizar(id: String, datos: Map<String, Any>) {
        if (id.isNotBlank()) ref().document(id).update(datos)
    }

    fun borrar(id: String) {
        if (id.isNotBlank()) ref().document(id).delete()
    }
}
