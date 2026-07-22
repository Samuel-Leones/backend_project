package com.accesorios.gestion.repository

import com.accesorios.gestion.model.Categoria
import org.springframework.data.jpa.repository.JpaRepository

interface CategoriaRepository : JpaRepository<Categoria, Long> {
    fun existsByNombre(nombre: String): Boolean
    fun existsByNombreAndIdNot(nombre: String, id: Long): Boolean
}
