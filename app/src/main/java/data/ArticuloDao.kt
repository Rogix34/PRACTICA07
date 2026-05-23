package com.ucsm.ejercicio.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticuloDao {

    @Insert
    suspend fun insertar(
        articulo: Articulo
    )

    @Update
    suspend fun actualizar(
        articulo: Articulo
    )

    @Delete
    suspend fun eliminar(
        articulo: Articulo
    )

    @Query(
        "SELECT * FROM articulos WHERE codigo = :codigo"
    )
    suspend fun buscarPorCodigo(
        codigo: Int
    ): Articulo?

    @Query(
        "DELETE FROM articulos WHERE codigo = :codigo"
    )
    suspend fun eliminarPorCodigo(
        codigo: Int
    )

    @Query(
        "SELECT * FROM articulos ORDER BY codigo ASC"
    )
    fun listarTodos():
            Flow<List<Articulo>>
}