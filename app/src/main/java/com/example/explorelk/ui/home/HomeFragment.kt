package com.example.explorelk.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.data.DestinationRepository
import com.example.explorelk.model.Category
import com.example.explorelk.model.Destination
import com.example.explorelk.ui.adapter.CategoryAdapter
import com.example.explorelk.ui.adapter.PopularDestinationAdapter
import com.example.explorelk.ui.adapter.RecommendedDestinationAdapter
import com.example.explorelk.ui.detail.DestinationDetailActivity
import com.google.android.material.card.MaterialCardView

class HomeFragment : Fragment() {

    private lateinit var repository: DestinationRepository

    private lateinit var rvCategories: RecyclerView
    private lateinit var rvPopularDestinations: RecyclerView
    private lateinit var rvRecommendedDestinations: RecyclerView

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var popularAdapter: PopularDestinationAdapter
    private lateinit var recommendedAdapter: RecommendedDestinationAdapter

    private lateinit var etSearch: EditText
    private lateinit var btnClearSearch: ImageButton
    private lateinit var btnNotification: ImageButton
    private lateinit var imgProfile: ImageView

    private lateinit var cardFeatured: MaterialCardView
    private lateinit var imgFeatured: ImageView
    private lateinit var tvFeaturedCategory: TextView
    private lateinit var tvFeaturedTitle: TextView
    private lateinit var tvFeaturedLocation: TextView
    private lateinit var tvFeaturedDesc: TextView
    private lateinit var btnExploreNow: View

    private lateinit var layoutDefaultContent: LinearLayout
    private lateinit var layoutEmptyState: LinearLayout
    private lateinit var btnResetSearch: View

    private var selectedCategory: String = "All"
    private var currentSearchQuery: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = DestinationRepository(requireContext())

        initViews(view)
        setupCategoriesRecyclerView()
        setupPopularRecyclerView()
        setupRecommendedRecyclerView()
        setupFeaturedBanner()
        setupSearch()
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        refreshData()
    }

    private fun initViews(view: View) {
        rvCategories = view.findViewById(R.id.rvCategories)
        rvPopularDestinations = view.findViewById(R.id.rvPopularDestinations)
        rvRecommendedDestinations = view.findViewById(R.id.rvRecommendedDestinations)

        etSearch = view.findViewById(R.id.etSearch)
        btnClearSearch = view.findViewById(R.id.btnClearSearch)
        btnNotification = view.findViewById(R.id.btnNotification)
        imgProfile = view.findViewById(R.id.imgProfile)

        cardFeatured = view.findViewById(R.id.cardFeatured)
        imgFeatured = view.findViewById(R.id.imgFeatured)
        tvFeaturedCategory = view.findViewById(R.id.tvFeaturedCategory)
        tvFeaturedTitle = view.findViewById(R.id.tvFeaturedTitle)
        tvFeaturedLocation = view.findViewById(R.id.tvFeaturedLocation)
        tvFeaturedDesc = view.findViewById(R.id.tvFeaturedDesc)
        btnExploreNow = view.findViewById(R.id.btnExploreNow)

        layoutDefaultContent = view.findViewById(R.id.layoutDefaultContent)
        layoutEmptyState = view.findViewById(R.id.layoutEmptyState)
        btnResetSearch = view.findViewById(R.id.btnResetSearch)
    }

    private fun setupCategoriesRecyclerView() {
        val categories = repository.getCategories()
        categoryAdapter = CategoryAdapter(categories) { category ->
            onCategorySelected(category)
        }
        rvCategories.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvCategories.adapter = categoryAdapter
    }

    private fun setupPopularRecyclerView() {
        val popularList = repository.getPopularDestinations()
        popularAdapter = PopularDestinationAdapter(
            popularList,
            onItemClick = { destination -> openDetailScreen(destination) },
            onFavoriteClick = { destination -> toggleFavorite(destination) }
        )
        rvPopularDestinations.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvPopularDestinations.adapter = popularAdapter
    }

    private fun setupRecommendedRecyclerView() {
        val recommendedList = repository.getRecommendedDestinations()
        recommendedAdapter = RecommendedDestinationAdapter(
            recommendedList,
            onItemClick = { destination -> openDetailScreen(destination) },
            onFavoriteClick = { destination -> toggleFavorite(destination) }
        )
        rvRecommendedDestinations.layoutManager = LinearLayoutManager(requireContext())
        rvRecommendedDestinations.adapter = recommendedAdapter
    }

    private fun setupFeaturedBanner() {
        val featured = repository.getFeaturedDestination()
        imgFeatured.setImageResource(featured.imageResId)
        tvFeaturedCategory.text = featured.category
        tvFeaturedTitle.text = featured.title
        tvFeaturedLocation.text = featured.location
        tvFeaturedDesc.text = featured.shortDescription

        val openFeatured = View.OnClickListener { openDetailScreen(featured) }
        cardFeatured.setOnClickListener(openFeatured)
        btnExploreNow.setOnClickListener(openFeatured)
    }

    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentSearchQuery = s?.toString().orEmpty()
                btnClearSearch.visibility = if (currentSearchQuery.isNotEmpty()) View.VISIBLE else View.GONE
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnClearSearch.setOnClickListener {
            etSearch.setText("")
        }

        btnResetSearch.setOnClickListener {
            etSearch.setText("")
            selectedCategory = "All"
            categoryAdapter.setSelectedCategory("All")
            applyFilters()
        }
    }

    private fun setupListeners() {
        btnNotification.setOnClickListener {
            Toast.makeText(requireContext(), "You have no new travel alerts.", Toast.LENGTH_SHORT).show()
        }

        imgProfile.setOnClickListener {
            Toast.makeText(requireContext(), "Welcome to ExploreLK!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun onCategorySelected(category: Category) {
        selectedCategory = category.name
        applyFilters()
    }

    private fun applyFilters() {
        val filtered = repository.filterDestinations(currentSearchQuery, selectedCategory)

        // If searching or filtering by specific category, update recommended list & show/hide components
        if (currentSearchQuery.isNotEmpty() || selectedCategory != "All") {
            layoutDefaultContent.visibility = View.GONE
            recommendedAdapter.updateData(filtered)
        } else {
            layoutDefaultContent.visibility = View.VISIBLE
            popularAdapter.updateData(repository.getPopularDestinations())
            recommendedAdapter.updateData(repository.getRecommendedDestinations())
        }

        if (filtered.isEmpty()) {
            layoutEmptyState.visibility = View.VISIBLE
            rvRecommendedDestinations.visibility = View.GONE
        } else {
            layoutEmptyState.visibility = View.GONE
            rvRecommendedDestinations.visibility = View.VISIBLE
        }
    }

    private fun toggleFavorite(destination: Destination) {
        val newState = repository.toggleFavorite(destination.id)
        val msg = if (newState) {
            getString(R.string.added_to_favorites)
        } else {
            getString(R.string.removed_from_favorites)
        }
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
        refreshData()
    }

    private fun refreshData() {
        setupFeaturedBanner()
        applyFilters()
    }

    private fun openDetailScreen(destination: Destination) {
        val intent = Intent(requireContext(), DestinationDetailActivity::class.java).apply {
            putExtra(DestinationDetailActivity.EXTRA_DESTINATION, destination)
        }
        startActivity(intent)
    }
}