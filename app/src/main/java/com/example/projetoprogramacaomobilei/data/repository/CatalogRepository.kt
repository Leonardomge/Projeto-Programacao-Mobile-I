package com.example.projetoprogramacaomobilei.data.repository

import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste

interface CatalogRepository {
    suspend fun listar(categoria: Categoria): List<CorpoCeleste>
    suspend fun buscarPorId(categoria: Categoria, id: String): CorpoCeleste? =
        listar(categoria).find { it.id == id }
}
