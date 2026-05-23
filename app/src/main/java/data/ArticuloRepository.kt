package com.ucsm.ejercicio.data

class ArticuloRepository(

    private val dao: ArticuloDao
) {

    fun listarTodos() =
        dao.listarTodos()

    suspend fun insertar(
        articulo: Articulo
    ) {
        dao.insertar(articulo)
    }

    suspend fun actualizar(
        articulo: Articulo
    ) {
        dao.actualizar(articulo)
    }

    suspend fun eliminarPorCodigo(
        codigo: Int
    ) {
        dao.eliminarPorCodigo(codigo)
    }

    suspend fun buscarPorCodigo(
        codigo: Int
    ): Articulo? {

        return dao.buscarPorCodigo(codigo)
    }
}