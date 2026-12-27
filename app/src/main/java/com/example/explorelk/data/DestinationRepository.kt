package com.example.explorelk.data

import android.content.Context
import com.example.explorelk.R
import com.example.explorelk.model.Category
import com.example.explorelk.model.Destination
import com.example.explorelk.model.TravelTip

class DestinationRepository(context: Context) {
    private val favoritesManager = FavoritesManager(context)

    fun getCategories(): List<Category> {
        val destinations = getRawDestinations()
        return listOf(
            Category("all", "All", R.drawable.ic_all, destinations.size, isSelected = true),
            Category("beaches", "Beaches", R.drawable.ic_beach, destinations.count { it.category == "Beaches" }),
            Category("mountains", "Mountains", R.drawable.ic_mountain, destinations.count { it.category == "Mountains" }),
            Category("waterfalls", "Waterfalls", R.drawable.ic_waterfall, destinations.count { it.category == "Waterfalls" }),
            Category("historical", "Historical", R.drawable.ic_historical, destinations.count { it.category == "Historical" }),
            Category("wildlife", "Wildlife", R.drawable.ic_wildlife, destinations.count { it.category == "Wildlife" }),
            Category("adventure", "Adventure", R.drawable.ic_adventure, destinations.count { it.category == "Adventure" })
        )
    }

    fun getFeaturedDestination(): Destination {
        val raw = getRawDestinations().first { it.id == "sigiriya" }
        return raw.copy(isFavorite = favoritesManager.isFavorite(raw.id))
    }

    fun getPopularDestinations(): List<Destination> {
        return getRawDestinations()
            .filter { it.isPopular }
            .map { it.copy(isFavorite = favoritesManager.isFavorite(it.id)) }
    }

    fun getRecommendedDestinations(): List<Destination> {
        return getRawDestinations()
            .map { it.copy(isFavorite = favoritesManager.isFavorite(it.id)) }
    }

    fun filterDestinations(query: String?, categoryName: String?): List<Destination> {
        var list = getRawDestinations()

        if (!categoryName.isNullOrEmpty() && categoryName != "All") {
            list = list.filter { it.category.equals(categoryName, ignoreCase = true) }
        }

        if (!query.isNullOrBlank()) {
            val q = query.trim().lowercase()
            list = list.filter {
                it.title.lowercase().contains(q) ||
                        it.location.lowercase().contains(q) ||
                        it.category.lowercase().contains(q) ||
                        it.shortDescription.lowercase().contains(q)
            }
        }

        return list.map { it.copy(isFavorite = favoritesManager.isFavorite(it.id)) }
    }

    fun getFavoriteDestinations(): List<Destination> {
        val favIds = favoritesManager.getFavoriteIds()
        return getRawDestinations()
            .filter { favIds.contains(it.id) }
            .map { it.copy(isFavorite = true) }
    }

    fun toggleFavorite(destinationId: String): Boolean {
        return favoritesManager.toggleFavorite(destinationId)
    }

    fun getTravelTips(): List<TravelTip> {
        return listOf(
            TravelTip(
                id = "tip_1",
                title = "Scenic Train Journeys",
                category = "Transport",
                description = "Book Kandy to Ella train tickets well in advance. The right-hand side offers the best mountain valley views!",
                iconResId = R.drawable.ic_trips
            ),
            TravelTip(
                id = "tip_2",
                title = "Temple Etiquette",
                category = "Culture",
                description = "Cover shoulders and knees when visiting sacred places like Tooth Temple or Sigiriya. Remove shoes and hats at entrances.",
                iconResId = R.drawable.ic_historical
            ),
            TravelTip(
                id = "tip_3",
                title = "Currency & Tuk-tuks",
                category = "Money",
                description = "Always carry cash (LKR) for street food and tuk-tuk rides. Agree on a price before starting or use ride-hailing apps in cities.",
                iconResId = R.drawable.ic_money
            ),
            TravelTip(
                id = "tip_4",
                title = "Best Season for Beaches",
                category = "Weather",
                description = "Visit South & West coast (Mirissa, Galle) from November to April. Visit East coast (Trincomalee, Arugam Bay) May to September.",
                iconResId = R.drawable.ic_beach
            ),
            TravelTip(
                id = "tip_5",
                title = "Wildlife & Elephant Gathering",
                category = "Nature",
                description = "Yala is best for leopards in dry season (Feb-July). Minneriya hosts the world's largest Asian Elephant gathering in August-September.",
                iconResId = R.drawable.ic_wildlife
            )
        )
    }

    private fun getRawDestinations(): List<Destination> {
        return listOf(
            Destination(
                id = "sigiriya",
                title = "Sigiriya Rock Fortress",
                category = "Historical",
                location = "Matale District, Central Province",
                rating = 4.9,
                reviewCount = 3420,
                shortDescription = "Ancient 5th-century palace fortress built on a sheer 200m granite rock peak.",
                fullDescription = "Sigiriya (Lion Rock) is an ancient rock fortress and palace ruin located in the central Matale District of Sri Lanka. Built by King Kasyapa in the 5th century AD, it features world-famous frescoes, the Mirror Wall, and massive lion paws guarding the final summit staircase.",
                imageResId = R.drawable.img_sigiriya,
                isFeatured = true,
                isPopular = true,
                bestTime = "January – April",
                entryFee = "$30 USD (approx LKR 10,000)",
                openingHours = "6:30 AM – 5:30 PM",
                highlights = listOf("Lion Paws Entrance", "Water Gardens", "Ancient Frescoes", "Panoramic Peak View")
            ),
            Destination(
                id = "ella",
                title = "Ella & Nine Arch Bridge",
                category = "Mountains",
                location = "Badulla District, Uva Province",
                rating = 4.8,
                reviewCount = 2890,
                shortDescription = "Misty mountain town renowned for the iconic colonial Nine Arch Viaduct Train Bridge.",
                fullDescription = "Ella is a peaceful hillside town surrounded by tea plantations, cloud forests, and dramatic mountain peaks. The Nine Arch Bridge, built during British colonial rule without a single piece of steel, is one of the world's most photogenic railway bridges.",
                imageResId = R.drawable.img_ella,
                isFeatured = false,
                isPopular = true,
                bestTime = "December – March",
                entryFee = "Free Access",
                openingHours = "Open 24 Hours",
                highlights = listOf("Nine Arch Railway Bridge", "Little Adam's Peak", "Ella Rock Hike", "Ravana Falls")
            ),
            Destination(
                id = "mirissa",
                title = "Mirissa Beach & Palms",
                category = "Beaches",
                location = "Matara District, Southern Province",
                rating = 4.7,
                reviewCount = 2150,
                shortDescription = "Tropical paradise famed for coconut tree hill, golden sands & whale watching.",
                fullDescription = "Mirissa is Sri Lanka's premier beach destination on the south coast. Famous for Coconut Tree Hill jutting into the turquoise Indian Ocean, vibrant beachside seafood cafes, and world-class Blue Whale watching tours.",
                imageResId = R.drawable.img_mirissa,
                isFeatured = false,
                isPopular = true,
                bestTime = "November – April",
                entryFee = "Free Access",
                openingHours = "Open 24 Hours",
                highlights = listOf("Coconut Tree Hill", "Blue Whale Watching", "Secret Beach", "Surfing & Sunset Spot")
            ),
            Destination(
                id = "kandy",
                title = "Kandy Temple & Lake",
                category = "Historical",
                location = "Kandy District, Central Province",
                rating = 4.7,
                reviewCount = 1940,
                shortDescription = "Sacred royal city housing the revered Temple of the Sacred Tooth Relic.",
                fullDescription = "Kandy, set on a plateau surrounded by mountains, was the last royal capital of Sri Lanka. At its heart lies Kandy Lake and Sri Dalada Maligawa (Temple of the Sacred Tooth Relic), one of Buddhism's most sacred pilgrimage sites.",
                imageResId = R.drawable.img_kandy,
                isFeatured = false,
                isPopular = true,
                bestTime = "January – April",
                entryFee = "LKR 2,000",
                openingHours = "5:30 AM – 8:00 PM",
                highlights = listOf("Tooth Relic Temple", "Kandy Lake Stroll", "Royal Botanical Gardens", "Cultural Dance Show")
            ),
            Destination(
                id = "galle",
                title = "Galle Fort & Lighthouse",
                category = "Historical",
                location = "Galle District, Southern Province",
                rating = 4.8,
                reviewCount = 2650,
                shortDescription = "UNESCO-listed Dutch colonial fortress with cobbled streets & ocean ramparts.",
                fullDescription = "Galle Fort is a living historic monument built by the Portuguese and expanded by the Dutch in the 17th century. Stroll along ancient stone ramparts, iconic whitewashed lighthouse, boutique shops, and charming cafes overlooking the ocean.",
                imageResId = R.drawable.img_galle,
                isFeatured = false,
                isPopular = true,
                bestTime = "October – April",
                entryFee = "Free Access",
                openingHours = "Open 24 Hours",
                highlights = listOf("Galle Lighthouse", "Dutch Rampart Walk", "Colonial Architecture", "Boutique Cafes")
            ),
            Destination(
                id = "nuwara_eliya",
                title = "Nuwara Eliya Hill Country",
                category = "Mountains",
                location = "Nuwara Eliya, Central Province",
                rating = 4.6,
                reviewCount = 1780,
                shortDescription = "Cool climate town known as 'Little England' with rolling green tea estates.",
                fullDescription = "Nestled 1,868m above sea level, Nuwara Eliya offers cool mountain breezes, Tudor-style colonial bungalows, manicured gardens, and world-renowned Ceylon tea plantations and factories.",
                imageResId = R.drawable.img_nuwara_eliya,
                isFeatured = false,
                isPopular = true,
                bestTime = "April – June",
                entryFee = "Free Access",
                openingHours = "Open 24 Hours",
                highlights = listOf("Pedro Tea Estate", "Gregory Lake Boating", "Victoria Park", "Post Office Building")
            ),
            Destination(
                id = "yala",
                title = "Yala National Park",
                category = "Wildlife",
                location = "Hambantota District, Southern Province",
                rating = 4.7,
                reviewCount = 2310,
                shortDescription = "Vast sanctuary boasting one of the world's highest densities of leopards.",
                fullDescription = "Yala is Sri Lanka's most visited national park, hugging the Indian Ocean. Its diverse ecosystems support Sri Lankan leopards, wild elephants, sloth bears, crocodiles, and over 215 bird species.",
                imageResId = R.drawable.img_yala,
                isFeatured = false,
                isPopular = false,
                bestTime = "February – July",
                entryFee = "$35 USD + Jeep Tour",
                openingHours = "6:00 AM – 6:00 PM",
                highlights = listOf("Leopard Safari Tour", "Wild Elephant Herds", "Crocodile Lagoons", "Sithulpawwa Rock Temple")
            ),
            Destination(
                id = "diyaluma",
                title = "Diyaluma Falls",
                category = "Waterfalls",
                location = "Badulla District, Uva Province",
                rating = 4.8,
                reviewCount = 1420,
                shortDescription = "Sri Lanka's 2nd highest waterfall featuring natural rock infinity pools at the top.",
                fullDescription = "Standing at 220 meters tall, Diyaluma Falls is a natural wonder. Visitors can hike to the top to swim in natural rock infinity pools with breathtaking precipice views of the valley below.",
                imageResId = R.drawable.img_diyaluma,
                isFeatured = false,
                isPopular = false,
                bestTime = "December – May",
                entryFee = "Free Access",
                openingHours = "Open 24 Hours",
                highlights = listOf("Upper Infinity Pools", "Natural Water Slides", "220m Cliff View", "Scenic Jungle Trek")
            )
        )
    }
}