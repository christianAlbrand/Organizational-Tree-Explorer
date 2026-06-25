package com.example.organizationaltreeexplorer

data class Empleado(
    val nombre: String,
    val puesto: String,
    val area: String,
    val correo: String?,
    val subordinados: MutableList<Empleado> = mutableListOf()


)

