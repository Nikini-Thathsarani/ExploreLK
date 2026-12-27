package com.example.explorelk.ui.explore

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
import com.example.explorelk.ui.adapter.CategoryAdapter
import com.example.explorelk.ui.adapter.RecommendedDestinationAdapter
import com.example.explorelk.ui.detail.DestinationDetailActivity

class ExploreFragment : Fragment() {

    private lateinit var repository: DestinationRepository
    private lateinit var rvExploreCategories: RecyclerView
    private lateinit var rvExploreDestinations: RecyclerView

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var destinationAdapter: RecommendedDestinationAdapter

    private var selectedCategory: String = "All"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_explore, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = DestinationRepository(requireContext())

        rvExploreCategories = view.findViewById(R.id.rvExploreCategories)
        rvExploreDestinations = view.findViewById(R.id.rvExploreDestinations)

        setupCategories()
        setupDestinations()
    }

    override fun onResume() {
        super.onResume()
        loadDestinations()
    }

    private fun setupCategories() {
        val categories = repository.getCategories()
        categoryAdapter = CategoryAdapter(categories) { category ->
            selectedCategory = category.name
            loadDestinations()
        }
        rvExploreCategories.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvExploreCategories.adapter = categoryAdapter
    }

    private fun setupDestinations() {
        destinationAdapter = RecommendedDestinationAdapter(
            emptyList(),
            onItemClick = { dest -> openDetail(dest) },
            onFavoriteClick = { dest ->
                repository.toggleFavorite(dest.id)
                loadDestinations()
            }
        )
        rvExploreDestinations.layoutManager = LinearLayoutManager(requireContext())
        rvExploreDestinations.adapter = destinationAdapter
        loadDestinations()
    }

    private fun loadDestinations() {
        val list = repository.filterDestinations(null, selectedCategory)
        destinationAdapter.updateData(list)
    }

    private fun openDetail(destination: Destination) {
        val intent = Intent(requireContext(), DestinationDetailActivity::class.java).apply {
            putExtra(DestinationDetailActivity.EXTRA_DESTINATION, destination)
        }
        startActivity(intent)
    }
}