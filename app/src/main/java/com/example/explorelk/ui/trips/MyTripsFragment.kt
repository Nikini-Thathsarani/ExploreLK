package com.example.explorelk.ui.trips

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.data.DestinationRepository
import com.example.explorelk.model.Destination
import com.example.explorelk.ui.adapter.RecommendedDestinationAdapter
import com.example.explorelk.ui.detail.DestinationDetailActivity

class MyTripsFragment : Fragment() {

    private lateinit var repository: DestinationRepository
    private lateinit var rvFavorites: RecyclerView
    private lateinit var layoutNoFavorites: LinearLayout
    private lateinit var adapter: RecommendedDestinationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_trips, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = DestinationRepository(requireContext())

        rvFavorites = view.findViewById(R.id.rvFavorites)
        layoutNoFavorites = view.findViewById(R.id.layoutNoFavorites)

        adapter = RecommendedDestinationAdapter(
            emptyList(),
            onItemClick = { dest -> openDetail(dest) },
            onFavoriteClick = { dest ->
                repository.toggleFavorite(dest.id)
                loadFavorites()
            }
        )
        rvFavorites.layoutManager = LinearLayoutManager(requireContext())
        rvFavorites.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        loadFavorites()
    }

    private fun loadFavorites() {
        val favorites = repository.getFavoriteDestinations()
        adapter.updateData(favorites)

        if (favorites.isEmpty()) {
            layoutNoFavorites.visibility = View.VISIBLE
            rvFavorites.visibility = View.GONE
        } else {
            layoutNoFavorites.visibility = View.GONE
            rvFavorites.visibility = View.VISIBLE
        }
    }

    private fun openDetail(destination: Destination) {
        val intent = Intent(requireContext(), DestinationDetailActivity::class.java).apply {
            putExtra(DestinationDetailActivity.EXTRA_DESTINATION, destination)
        }
        startActivity(intent)
    }
}