package com.example.projetoprogramacaomobilei

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.projetoprogramacaomobilei.databinding.FragmentCuriositiesBinding

class CuriositiesFragment : Fragment() {
    companion object {
        private const val CURIOSITIES_KEY = "curiosities"
        private const val CURRENT_INDEX_KEY = "currentIndex"

        fun newInstance(curiosities: List<String>): CuriositiesFragment {
            val arguments = Bundle()
            arguments.putStringArrayList(CURIOSITIES_KEY, ArrayList(curiosities))
            val fragment = CuriositiesFragment()
            fragment.arguments = arguments
            return fragment
        }
    }

    // O binding só existe enquanto a View do Fragment existe (entre onCreateView e onDestroyView)
    private var _binding: FragmentCuriositiesBinding? = null
    private val binding get() = _binding!!

    private var curiosities: List<String> = emptyList()
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        curiosities = requireArguments().getStringArrayList(CURIOSITIES_KEY).orEmpty()
        currentIndex = savedInstanceState?.getInt(CURRENT_INDEX_KEY) ?: 0
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCuriositiesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.previousCuriosityButton.setOnClickListener {
            currentIndex--
            updateCuriosityViews()
        }
        binding.nextCuriosityButton.setOnClickListener {
            currentIndex++
            updateCuriosityViews()
        }
        updateCuriosityViews()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(CURRENT_INDEX_KEY, currentIndex)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun updateCuriosityViews() {
        val curiosity = curiosities.getOrNull(currentIndex) ?: return
        binding.curiosityCounterTextView.text =
            getString(R.string.curiosity_counter, currentIndex + 1, curiosities.size)
        binding.curiosityTextView.text = curiosity
        binding.previousCuriosityButton.isEnabled = currentIndex > 0
        binding.nextCuriosityButton.isEnabled = currentIndex < curiosities.lastIndex
    }
}
