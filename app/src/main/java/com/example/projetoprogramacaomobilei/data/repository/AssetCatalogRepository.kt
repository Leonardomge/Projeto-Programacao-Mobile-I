package com.example.projetoprogramacaomobilei.data.repository

import android.content.Context
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class AssetCatalogRepository(
    private val lerArquivo: (String) -> String,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
    private val latenciaMillis: Long = 400,
) : CatalogRepository {
    constructor(context: Context) : this(
        lerArquivo = { arquivo ->
            context.applicationContext.assets.open("catalogo/$arquivo").bufferedReader().use { it.readText() }
        },
    )

    private val json = Json { ignoreUnknownKeys = true }
    private val cache = mutableMapOf<Categoria, List<CorpoCeleste>>()
    private val mutex = Mutex()

    override suspend fun listar(categoria: Categoria): List<CorpoCeleste> = withContext(ioDispatcher) {
        mutex.withLock {
            cache[categoria] ?: run {
                // Simula a latência de uma fonte remota apenas na primeira leitura de cada catálogo.
                delay(latenciaMillis)
                json.decodeFromString<List<CorpoCeleste>>(lerArquivo(categoria.arquivo))
                    .also { cache[categoria] = it }
            }
        }
    }
}
