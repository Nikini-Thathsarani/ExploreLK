package com.example.explorelk.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.data.DestinationRepository
import com.example.explorelk.ui.adapter.TravelTipAdapter

class ProfileFragment : Fragment() {

    private lateinit var repository: DestinationRepository
    private lateinit var tvSavedCount: TextView
    private lateinit var rvTravelTips: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = DestinationRepository(requireContext())

        tvSavedCount = view.findViewById(R.id.tvSavedCount)
        rvTravelTips = view.findViewById(R.id.rvTravelTips)

        val tips = repository.getTravelTips()
        rvTravelTips.layoutManager = LinearLayoutManager(requireContext())
        rvTravelTips.adapter = TravelTipAdapter(tips)
    }

    override fun onResume() {
        super.onResume()
        val favCount = repository.getFavoriteDestinations().size
        tvSavedCount.text = favCount.toString()
    }
}