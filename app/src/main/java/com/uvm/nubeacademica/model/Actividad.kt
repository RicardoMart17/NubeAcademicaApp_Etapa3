package com.uvm.nubeacademica.model

data class Actividad(
    val id: String = "",
    val titulo: String = "",
    val curso: String = "",
    val descripcion: String = "",
    val fechaEntrega: String = "",
    val estado: String = "pendiente"
)
