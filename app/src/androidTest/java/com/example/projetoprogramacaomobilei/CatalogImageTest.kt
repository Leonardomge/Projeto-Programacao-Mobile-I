package com.example.projetoprogramacaomobilei

import android.graphics.BitmapFactory
import androidx.test.platform.app.InstrumentationRegistry
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.repository.AssetCatalogRepository
import com.example.projetoprogramacaomobilei.ui.components.celestialDrawables
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogImageTest {
    @Test fun todasAs166ImagensPodemSerDecodificadasDoApk() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val repository = AssetCatalogRepository(context)
        var count = 0
        Categoria.entries.forEach { category ->
            repository.listar(category).forEach { item ->
                val drawable = requireNotNull(celestialDrawables[item.imagem]) { "Imagem ausente: ${item.nome}" }
                val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                BitmapFactory.decodeResource(context.resources, drawable, options)
                assertTrue("JPEG inválido: ${item.nome}", options.outWidth > 0 && options.outHeight > 0)
                count++
            }
        }
        assertEquals(166, count)
    }
}
