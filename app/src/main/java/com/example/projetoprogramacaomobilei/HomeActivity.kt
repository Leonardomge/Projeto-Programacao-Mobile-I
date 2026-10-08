package com.example.projetoprogramacaomobilei

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projetoprogramacaomobilei.data.CelestialBody
import com.example.projetoprogramacaomobilei.data.CelestialBodyMocks
import com.example.projetoprogramacaomobilei.databinding.ActivityHomeBinding
import com.example.projetoprogramacaomobilei.databinding.CelestialBodyButtonLayoutBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // O app eh sempre escuro: mantem os ícones das barras do sistema claros mesmo no tema claro do celular
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        binding = ActivityHomeBinding.inflate(layoutInflater)

        setContentView(binding.root)
        binding.celestialBodiesList.adapter =
            CelestialBodyListAdapter(CelestialBodyMocks.celestialBodies) { celestialBody ->
                openCelestialBodyDetail(celestialBody)
            }
        binding.celestialBodiesList.layoutManager = LinearLayoutManager(this)
    }

    private fun openCelestialBodyDetail(celestialBody: CelestialBody) {
        val intent = Intent(this, CelestialBodyDetailActivity::class.java)
        intent.putExtra(CelestialBodyDetailActivity.CELESTIAL_BODY_ID_KEY, celestialBody.id)
        startActivity(intent)
    }
}

class CelestialBodyListAdapter(
    private val list: List<CelestialBody>,
    private val onItemClick: (CelestialBody) -> Unit,
) : RecyclerView.Adapter<CelestialBodyListAdapter.ViewHolder>() {

    class ViewHolder(val binding: CelestialBodyButtonLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val buttonBinding =
            CelestialBodyButtonLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(buttonBinding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val celestialBody = list[position]

        holder.binding.celestialBodyButton.text = celestialBody.name
        holder.binding.celestialBodyButton.setOnClickListener {
            onItemClick(celestialBody)
        }
    }

    override fun getItemCount(): Int = list.size
}
