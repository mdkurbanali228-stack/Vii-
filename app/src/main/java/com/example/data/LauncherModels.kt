package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.example.R

enum class NavTab(val label: String) {
    FOR_YOU("For you"),
    APPS("Apps"),
    CHANNELS("Channels"),
    AMBIENT("Ambient")
}

enum class AppFilter(val label: String) {
    ALL("All"),
    FAVORITES("Favorites"),
    TV_APPS("TV Apps"),
    SYSTEM("System")
}

enum class AccentTheme(val label: String, val swatch: Color) {
    AURORA("Aurora", Color(0xFF38E8FF)),
    SUNSET("Sunset", Color(0xFFFFB85C)),
    EMERALD("Emerald", Color(0xFF3CE6A6)),
    NEBULA("Nebula", Color(0xFFB088FF))
}

enum class WallpaperScene(
    val id: String,
    val title: String,
    val location: String,
    val subtitle: String,
    val badge: String,
    @param:DrawableRes val drawableRes: Int
) {
    AURORA_FJORD("aurora", "Nordic Aurora", "Lofoten Islands • 4K HDR", "Your cinema home is ready. Launch favorite apps, browse channels, or drift into Ambient Mode.", "FEATURED", R.drawable.img_hero_aurora),
    DESERT_TWILIGHT("cinema", "Canyon Twilight", "Red Rock Arches • Dolby Atmos", "Warm golden horizon hues engineered for comfortable evening TV viewing across the living room.", "CINEMA", R.drawable.img_hero_cinema),
    BIOLUMINESCENT_COAST("ocean", "Midnight Tide", "Volcanic Coast • OLED Dark", "Deep ocean contrast with crisp D-pad focus rings so every app and channel pops effortlessly.", "SERENE", R.drawable.img_hero_ocean),
    COSMIC_NEBULA("nebula", "Stellar Drift", "Deep Space • Ambient Edition", "Minimal sapphire stardust crafted for ultra-clean distractions-free Smart TV navigation.", "MINIMAL", R.drawable.img_hero_nebula)
}

data class AppEntry(
    val packageName: String,
    val label: String,
    val isTvApp: Boolean,
    val isSystemApp: Boolean,
    val isFavorite: Boolean,
    val iconBitmap: ImageBitmap?,
    val bannerBitmap: ImageBitmap?,
    val tintColor: Color
)

data class ChannelCard(
    val id: String,
    val title: String,
    val subtitle: String,
    val tag: String,
    val category: String,
    @param:DrawableRes val artworkRes: Int,
    val preferredPackages: List<String>,
    val accentHex: Color
)

data class NetworkStatus(
    val isConnected: Boolean = false,
    val isWifi: Boolean = false,
    val isEthernet: Boolean = false,
    val label: String = "Offline"
)

data class DeviceStats(
    val ramUsedPercent: Int = 0,
    val ramSummary: String = "—",
    val storageUsedPercent: Int = 0,
    val storageSummary: String = "—"
)

data class LauncherPrefs(
    val favoritePackages: Set<String> = emptySet(),
    val accentTheme: AccentTheme = AccentTheme.AURORA,
    val wallpaperScene: WallpaperScene = WallpaperScene.AURORA_FJORD,
    val autoRotateHero: Boolean = true,
    val use24HourClock: Boolean = false,
    val showHealthStrip: Boolean = true,
    val compactCards: Boolean = false
)

object CuratedChannels {
    val items: List<ChannelCard> = listOf(
        ChannelCard("movies_hub", "Cinema & Streaming", "Jump straight into movies, series, and 4K shows", "4K HDR", "Movies & Shows", R.drawable.img_hero_cinema, listOf("com.netflix.ninja", "com.netflix.mediaclient", "com.amazon.amazonvideo.livingroom", "com.amazon.avod.thirdpartyclient", "com.disney.disneyplus", "com.google.android.youtube.tv", "com.google.android.youtube"), Color(0xFFFFB85C)),
        ChannelCard("video_hub", "YouTube & Live", "Trending videos, creators, and live streams", "LIVE", "Video", R.drawable.img_hero_aurora, listOf("com.google.android.youtube.tv", "com.google.android.youtube", "com.teamsmart.videomanager.tv", "org.videolan.vlc"), Color(0xFF38E8FF)),
        ChannelCard("music_hub", "Music & Atmosphere", "Background playlists, concerts, and spatial audio", "AUDIO", "Music", R.drawable.img_hero_nebula, listOf("com.spotify.tv.android", "com.spotify.music", "com.google.android.apps.youtube.music", "com.google.android.youtube.tv"), Color(0xFFB088FF)),
        ChannelCard("sports_hub", "Sports & Highlights", "Live matches, scores, and instant replays", "MATCHDAY", "Sports", R.drawable.img_hero_ocean, listOf("com.hotstar.tv", "in.startv.hotstar", "com.sonyliv", "com.espn.score_center", "com.google.android.youtube.tv", "com.google.android.youtube"), Color(0xFF3CE6A6)),
        ChannelCard("media_hub", "Local Media Player", "Play USB drives, MKV movies, and home videos", "USB / LAN", "Media", R.drawable.img_hero_cinema, listOf("org.videolan.vlc", "org.xbmc.kodi", "com.mxtech.videoplayer.ad", "com.google.android.apps.photos"), Color(0xFF5B8CFF)),
        ChannelCard("store_hub", "Get More TV Apps", "Browse games, streaming apps, and tools", "STORE", "Discover", R.drawable.img_hero_nebula, listOf("com.android.vending"), Color(0xFF38E8FF))
    )
}
