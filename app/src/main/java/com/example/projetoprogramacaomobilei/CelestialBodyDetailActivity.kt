package com.example.projetoprogramacaomobilei

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.fragment.app.commit
import com.example.projetoprogramacaomobilei.data.CelestialBody
import com.example.projetoprogramacaomobilei.data.CelestialBodyMocks
import com.example.projetoprogramacaomobilei.data.DwarfPlanet
import com.example.projetoprogramacaomobilei.databinding.ActivityCelestialBodyDetailBinding
import com.example.projetoprogramacaomobilei.databinding.TitleAndValueLayoutBinding

class CelestialBodyDetailActivity : AppCompatActivity() {
    companion object {
        const val CELESTIAL_BODY_ID_KEY = "celestialBodyId"
    }

    private lateinit var binding: ActivityCelestialBodyDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        binding = ActivityCelestialBodyDetailBinding.inflate(layoutInflater)

        setContentView(binding.root)
        setSupportActionBar(binding.celestialBodyDetailToolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        val celestialBodyId = intent.getStringExtra(CELESTIAL_BODY_ID_KEY)
        val celestialBody = celestialBodyId?.let { CelestialBodyMocks.findById(it) }
        if (celestialBody == null) {
            finish()
            return
        }

        binding.celestialBodyNameTextView.text = celestialBody.name
        binding.celestialBodyImageView.setImageResource(celestialBody.imageRes)
        binding.celestialBodyImageView.contentDescription =
            getString(R.string.celestial_body_image, celestialBody.name)
        binding.celestialBodyDescriptionTextView.text = celestialBody.description
        createFactsViews(celestialBody)
        createDwarfPlanetsViews(celestialBody.dwarfPlanets)

        // Na recriação da tela (ex:rotação) o FragmentManager já restaura o Fragment sozinho
        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                setReorderingAllowed(true)
                add(
                    R.id.curiosities_fragment_container,
                    CuriositiesFragment.newInstance(celestialBody.curiosities)
                )
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun createFactsViews(celestialBody: CelestialBody) {
        addTitleAndValueView(
            binding.factsContainer,
            getString(R.string.temperature),
            celestialBody.temperature
        )
        addTitleAndValueView(binding.factsContainer, getString(R.string.size), celestialBody.size)
        addTitleAndValueView(
            binding.factsContainer,
            getString(R.string.distance_from_earth),
            celestialBody.distanceFromEarth ?: getString(R.string.you_are_here)
        )
    }

    private fun createDwarfPlanetsViews(dwarfPlanets: List<DwarfPlanet>) {
        binding.dwarfPlanetsContainer.isVisible = dwarfPlanets.isNotEmpty()
        for (dwarfPlanet in dwarfPlanets) {
            addTitleAndValueView(
                binding.dwarfPlanetsContainer,
                dwarfPlanet.name,
                dwarfPlanet.description
            )
        }
    }

    private fun addTitleAndValueView(container: ViewGroup, title: String, value: String) {
        val titleAndValue = TitleAndValueLayoutBinding.inflate(layoutInflater, container, false)
        titleAndValue.titleTextView.text = title
        titleAndValue.valueTextView.text = value
        container.addView(titleAndValue.root)
    }
}
