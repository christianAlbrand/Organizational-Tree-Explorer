package com.example.organizationaltreeexplorer

class Empresa {

    fun construirEmpresa(): Empleado {

        val director = Empleado(
            "Carlos Gomez",
            "Director General",
            "Direccion",
            "carlos@empresa.com"
        )

        val gerenteVentas = Empleado(
            "Laura Perez",
            "Gerente",
            "Ventas",
            "laura@empresa.com"
        )

        val gerenteFinanzas = Empleado(
            "Miguel Torres",
            "Gerente",
            "Finanzas",
            "miguel@empresa.com"
        )

        val gerenteTI = Empleado(
            "Andrea Ruiz",
            "Gerente",
            "TI",
            "andrea@empresa.com"
        )

        director.subordinados.addAll(
            listOf(
                gerenteVentas,
                gerenteFinanzas,
                gerenteTI
            )
        )

        crearSupervisores(gerenteVentas, "Ventas")
        crearSupervisores(gerenteFinanzas, "Finanzas")
        crearSupervisores(gerenteTI, "TI")

        return director
    }

    fun crearSupervisores(
        gerente: Empleado,
        area: String
    ) {

        repeat(2) { i ->

            val supervisor = Empleado(
                "Supervisor ${i + 1} $area",
                "Supervisor",
                area,
                "sup${i + 1}@empresa.com"
            )

            repeat(2) { j ->

                val correo =
                    if (i == 1 && j == 1)
                        null
                    else
                        "empleado${i}${j}@empresa.com"

                supervisor.subordinados.add(
                    Empleado(
                        "Empleado ${i + 1}.${j + 1}",
                        "Empleado",
                        area,
                        correo
                    )
                )
            }

            gerente.subordinados.add(supervisor)
        }
    }

    fun mostrarArbol(
        empleado: Empleado,
        nivel: Int = 0
    ) {

        println("${"    ".repeat(nivel)}- ${empleado.puesto}: ${empleado.nombre}")

        for (sub in empleado.subordinados) {
            mostrarArbol(sub, nivel + 1)
        }
    }

    fun buscarEmpleado(
        empleado: Empleado,
        nombre: String
    ): Empleado? {

        if (empleado.nombre.equals(nombre, true))
            return empleado

        for (sub in empleado.subordinados) {
            val encontrado = buscarEmpleado(sub, nombre)

            if (encontrado != null)
                return encontrado
        }

        return null
    }

    fun contarEmpleados(
        empleado: Empleado
    ): Int {

        var total = 1

        for (sub in empleado.subordinados)
            total += contarEmpleados(sub)

        return total
    }

    fun profundidad(
        empleado: Empleado
    ): Int {

        if (empleado.subordinados.isEmpty())
            return 1

        var mayor = 0

        for (sub in empleado.subordinados)
            mayor = maxOf(mayor, profundidad(sub))

        return mayor + 1
    }

    fun empleadosSinCorreo(
        empleado: Empleado
    ) {

        if (empleado.correo.isNullOrBlank())
            println(empleado.nombre)

        for (sub in empleado.subordinados)
            empleadosSinCorreo(sub)
    }

    fun contarPorArea(
        empleado: Empleado,
        mapa: MutableMap<String, Int>
    ) {

        mapa[empleado.area] = mapa.getOrDefault(empleado.area, 0) + 1

        for (sub in empleado.subordinados)
            contarPorArea(sub, mapa)
    }
}