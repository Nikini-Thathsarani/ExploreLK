package com.example.explorelk.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.explorelk.R
import com.example.explorelk.data.DestinationRepository
import com.example.explorelk.model.Destination
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import java.util.Locale

class DestinationDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_DESTINATION = "extra_destination"
    }

    private lateinit var repository: DestinationRepository
    private var destination: Destination? = null

    private lateinit var imgHero: ImageView
    private lateinit var btnBack: ImageButton
    private lateinit var btnFavorite: ImageButton
    private lateinit var tvCategory: TextView
    private lateinit var tvRating: TextView
    private lateinit var tvTitle: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvDescription: TextView
    private lateinit var chipGroupHighlights: ChipGroup
    private lateinit var tvBestTime: TextView
    private lateinit var tvEntryFee: TextView
    private lateinit var tvOpeningHours: TextView
    private lateinit var btnShare: MaterialButton
    private lateinit var btnGetDirections: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_destination_detail)

        repository = DestinationRepository(this)
        destination = getDestinationFromIntent()

        initViews()
        bindDestinationData()
        setupListeners()
    }

    @Suppress("DEPRECATION")
    private fun getDestinationFromIntent(): Destination? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(EXTRA_DESTINATION, Destination::class.java)
        } else {
            intent.getSerializableExtra(EXTRA_DESTINATION) as? Destination
        }
    }

    private fun initViews() {
        imgHero = findViewById(R.id.imgHero)
        btnBack = findViewById(R.id.btnBack)
        btnFavorite = findViewById(R.id.btnDetailFavorite)
        tvCategory = findViewById(R.id.tvDetailCategory)
        tvRating = findViewById(R.id.tvDetailRating)
        tvTitle = findViewById(R.id.tvDetailTitle)
        tvLocation = findViewById(R.id.tvDetailLocation)
        tvDescription = findViewById(R.id.tvDetailDescription)
        chipGroupHighlights = findViewById(R.id.chipGroupHighlights)
        tvBestTime = findViewById(R.id.tvBestTime)
        tvEntryFee = findViewById(R.id.tvEntryFee)
        tvOpeningHours = findViewById(R.id.tvOpeningHours)
        btnShare = findViewById(R.id.btnShare)
        btnGetDirections = findViewById(R.id.btnGetDirections)
    }

    private fun bindDestinationData() {
        val dest = destination ?: return

        imgHero.setImageResource(dest.imageResId)
        tvCategory.text = dest.category
        tvRating.text = String.format(Locale.US, "%.1f (%d reviews)", dest.rating, dest.reviewCount)
        tvTitle.text = dest.title
        tvLocation.text = dest.location
        tvDescription.text = dest.fullDescription
        tvBestTime.text = dest.bestTime
        tvEntryFee.text = dest.entryFee
        tvOpeningHours.text = dest.openingHours

        updateFavoriteIcon(dest.isFavorite)

        // Highlights Chips
        chipGroupHighlights.removeAllViews()
        for (highlight in dest.highlights) {
            val chip = Chip(this).apply {
                text = highlight
                isClickable = false
                isCheckable = false
                setChipBackgroundColorResource(R.color.chip_bg)
                setTextColor(resources.getColor(R.color.text_color, theme))
            }
            chipGroupHighlights.addView(chip)
        }
    }

    private fun updateFavoriteIcon(isFav: Boolean) {
        val icon = if (isFav) R.drawable.ic_favorite else R.drawable.ic_favorite_border
        btnFavorite.setImageResource(icon)
    }

    private fun setupListeners() {
        btnBack.setOnClickListener { finish() }

        btnFavorite.setOnClickListener {
            val dest = destination ?: return@setOnClickListener
            val newState = repository.toggleFavorite(dest.id)
            dest.isFavorite = newState
            updateFavoriteIcon(newState)

            val msg = if (newState) {
                getString(R.string.added_to_favorites)
            } else {
                getString(R.string.removed_from_favorites)
            }
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        btnShare.setOnClickListener {
            val dest = destination ?: return@setOnClickListener
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, dest.title)
                putExtra(Intent.EXTRA_TEXT, getString(R.string.share_text, dest.title) + "\nLocation: " + dest.location)
            }
            startActivity(Intent.createChooser(shareIntent, "Share Destination"))
        }

        btnGetDirections.setOnClickListener {
            val dest = destination ?: return@setOnClickListener
            val gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode("${dest.title}, ${dest.location}, Sri Lanka"))
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode("${dest.title}, ${dest.location}, Sri Lanka")))
                startActivity(browserIntent)
            }
        }
    }
}