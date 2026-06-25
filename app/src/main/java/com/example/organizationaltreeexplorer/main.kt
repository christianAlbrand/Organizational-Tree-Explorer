package com.example.organizationaltreeexplorer

fun main() {

    val empresa = Empresa()
    val director = empresa.construirEmpresa()

    println("===== ORGANIGRAMA =====")
    empresa.mostrarArbol(director)

    println("\nTotal de empleados: ${empresa.contarEmpleados(director)}")
    println("Profundidad: ${empresa.profundidad(director)}")

    println("\nEmpleados sin correo:")
    empresa.empleadosSinCorreo(director)

    println("\nBuscar empleado:")
    val encontrado = empresa.buscarEmpleado(director, "Empleado 2.2")

    if (encontrado != null)
        println("Encontrado: ${encontrado.nombre}")
    else
        println("No encontrado")

    val mapa = mutableMapOf<String, Int>()

    empresa.contarPorArea(director, mapa)

    println("\n=== EMPLEADOS POR AREA ===")

    mapa.forEach {
        println("${it.key}: ${it.value}")
    }

    val promedio = mapa.values.average()

    println("\nPromedio por área: %.2f".format(promedio))
}