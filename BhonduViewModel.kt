package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BhonduDatabase
import com.example.data.model.*
import com.example.data.repository.BhonduRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class ScreenTab {
    HOME,
    REELS,
    WATCH,
    MESSENGER,
    GROUPS,
    MARKETPLACE,
    NOTIFICATIONS,
    MENU,
    PROFILE,
    LIVE,
    CREATOR_STUDIO,
    ADS_MANAGER,
    ADMIN_PANEL,
    SETTINGS,
    EVENTS,
    PAGES,
    FRIENDS,
    SAVED
}

class BhonduViewModel(application: Application) : AndroidViewModel(application) {

    private val db = BhonduDatabase.getDatabase(application)
    val repository = BhonduRepository(db.bhonduDao(), viewModelScope)

    // Current navigation tab
    private val _currentTab = MutableStateFlow(ScreenTab.HOME)
    val currentTab: StateFlow<ScreenTab> = _currentTab.asStateFlow()

    // Active conversation ID for ChatDetailScreen
    private val _activeConversationId = MutableStateFlow<String?>(null)
    val activeConversationId: StateFlow<String?> = _activeConversationId.asStateFlow()

    // Active story viewer index
    private val _activeStoryIndex = MutableStateFlow<Int?>(null)
    val activeStoryIndex: StateFlow<Int?> = _activeStoryIndex.asStateFlow()

    // Global Search Query
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Active Feed Filter
    private val _feedFilter = MutableStateFlow("LATEST") // LATEST, FOR_YOU, FOLLOWING
    val feedFilter: StateFlow<String> = _feedFilter.asStateFlow()

    // Expose repository state flows
    val currentUser = repository.currentUser
    val isAuthenticated = repository.isAuthenticated
    val currentLanguage = repository.currentLanguage
    val themeMode = repository.themeMode
    val posts = repository.posts
    val comments = repository.comments
    val stories = repository.stories
    val reels = repository.reels
    val watchVideos = repository.watchVideos
    val conversations = repository.conversations
    val messages = repository.messages
    val groups = repository.groups
    val pages = repository.pages
    val events = repository.events
    val marketplaceItems = repository.marketplaceItems
    val notifications = repository.notifications
    val liveStream = repository.liveStream
    val creatorAnalytics = repository.creatorAnalytics
    val ads = repository.ads
    val reports = repository.reports
    val searchHistory = repository.searchHistory
    val suggestedUsers = repository.suggestedUsers
    val sessions = repository.sessions

    fun navigateToTab(tab: ScreenTab) {
        _currentTab.value = tab
    }

    fun openConversation(convoId: String) {
        _activeConversationId.value = convoId
    }

    fun closeConversation() {
        _activeConversationId.value = null
    }

    fun openStory(index: Int) {
        _activeStoryIndex.value = index
    }

    fun closeStory() {
        _activeStoryIndex.value = null
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setFeedFilter(filter: String) {
        _feedFilter.value = filter
    }

    // Helper translation string lookup
    fun string(key: String): String {
        return StringsHelper.get(key, currentLanguage.value)
    }
}
