package com.example.explorelk.ui.map

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.data.DestinationRepository
import com.example.explorelk.model.Destination
import com.example.explorelk.ui.adapter.RecommendedDestinationAdapter
import com.example.explorelk.ui.detail.DestinationDetailActivity

class MapFragment : Fragment() {

    private lateinit var repository: DestinationRepository
    private lateinit var rvMapDestinations: RecyclerView
    private lateinit var adapter: RecommendedDestinationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_map, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = DestinationRepository(requireContext())

        rvMapDestinations = view.findViewById(R.id.rvMapDestinations)
        adapter = RecommendedDestinationAdapter(
            emptyList(),
            onItemClick = { dest -> openDetail(dest) },
            onFavoriteClick = { dest ->
                repository.toggleFavorite(dest.id)
                loadMapDestinations()
            }
        )
        rvMapDestinations.layoutManager = LinearLayoutManager(requireContext())
        rvMapDestinations.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        loadMapDestinations()
    }

    private fun loadMapDestinations() {
        val destinations = repository.getRecommendedDestinations()
        adapter.updateData(destinations)
    }

    private fun openDetail(destination: Destination) {
        val intent = Intent(requireContext(), DestinationDetailActivity::class.java).apply {
            putExtra(DestinationDetailActivity.EXTRA_DESTINATION, destination)
        }
        startActivity(intent)
    }
}