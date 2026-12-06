package com.example.projetoprogramacaomobilei

import android.app.Application
import com.example.projetoprogramacaomobilei.data.repository.AssetCatalogRepository
import com.example.projetoprogramacaomobilei.data.repository.CatalogRepository

class UniverseApplication : Application() {
    val repository: CatalogRepository by lazy { AssetCatalogRepository(this) }
}
