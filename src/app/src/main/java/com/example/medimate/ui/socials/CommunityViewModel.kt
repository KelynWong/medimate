package com.example.medimate.ui.socials

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters
import java.util.UUID

data class ForumPost(
    val id: String = UUID.randomUUID().toString(),
    val author: String,
    val title: String,
    val body: String = "",
    val timeMillis: Long,
    var likes: Int = 0,
    var isLiked: Boolean = false,
    val comments: MutableList<CommentData> = mutableListOf(),
    val profileImageUrl: String = "",
    val category: PostCategory = PostCategory.GENERAL,
    var isPinned: Boolean = false,
    var isArchived: Boolean = false
)

data class CommentData(
    val id: String = UUID.randomUUID().toString(),
    val author: String,
    val text: String,
    val timeMillis: Long,
    var likes: Int = 0,
    var isLiked: Boolean = false
)

enum class PostCategory(val displayName: String) {
    GENERAL("General"),
    MEDICATION("Medication"),
    HEALTH_TIPS("Health Tips"),
    SUPPORT("Support"),
    ACHIEVEMENTS("Achievements")
}

// Helper to convert timestamps into "time ago" text
fun timeAgoString(timeMillis: Long): String {
    val diffSec = ((System.currentTimeMillis() - timeMillis) / 1000f).coerceAtLeast(0f).toLong()
    val diffMin = diffSec / 60
    val diffHours = diffMin / 60
    val diffDays = diffHours / 24

    return when {
        diffSec < 60 -> "${diffSec}s ago"
        diffMin < 60 -> "${diffMin}m ago"
        diffHours < 24 -> "${diffHours}h ago"
        else -> "${diffDays}d ago"
    }
}

class CommunityViewModel : ViewModel() {
    private val _posts = MutableStateFlow<List<ForumPost>>(emptyList())
    val posts: StateFlow<List<ForumPost>> = _posts.asStateFlow()

    private val _selectedCategory = MutableStateFlow<PostCategory?>(null)
    val selectedCategory: StateFlow<PostCategory?> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _showArchived = MutableStateFlow(false)
    val showArchived: StateFlow<Boolean> = _showArchived.asStateFlow()

    private val _selectedDate = mutableStateOf(LocalDate.now())
    val selectedDate: State<LocalDate> = _selectedDate

    private val _selectedView = mutableStateOf("week")
    val selectedView: State<String> = _selectedView

    // Sample posts to ensure scrolling
    private val initialPosts = listOf(
        ForumPost(
            author = "Alice",
            title = "What are the side effects of medication X?",
            body = "I've been taking medication X for a week and I'm not sure what to expect...",
            likes = 5,
            timeMillis = System.currentTimeMillis() - (2 * 60 * 60 * 1000), // 2 hours ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Alice",
            category = PostCategory.MEDICATION
        ),
        ForumPost(
            author = "Bob",
            title = "How do you manage multiple medications?",
            body = "I have 3 different pills per day. Any tips on organizing them?",
            likes = 2,
            timeMillis = System.currentTimeMillis() - (45 * 60 * 1000), // 45 minutes ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Bob",
            category = PostCategory.HEALTH_TIPS
        ),
        ForumPost(
            author = "Charlie",
            title = "Struggling with side effects",
            body = "Sometimes my medication upsets my stomach. Any safe remedies?",
            likes = 0,
            timeMillis = System.currentTimeMillis() - (3 * 60 * 60 * 1000), // 3 hours ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Charlie",
            category = PostCategory.SUPPORT
        ),
        ForumPost(
            author = "Dana",
            title = "Best time to take vitamins?",
            body = "Morning, afternoon, or night? My schedule is hectic!",
            likes = 1,
            timeMillis = System.currentTimeMillis() - (90 * 60 * 1000), // 1.5 hours ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Dana",
            category = PostCategory.HEALTH_TIPS
        ),
        ForumPost(
            author = "Evelyn",
            title = "Need advice on medication routine",
            body = "I'm new to this. I'd love some advice on building a daily habit.",
            likes = 3,
            timeMillis = System.currentTimeMillis() - (10 * 60 * 1000), // 10 minutes ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Evelyn",
            category = PostCategory.SUPPORT
        ),
        ForumPost(
            author = "Frank",
            title = "Sharing a quick tip!",
            body = "Using a pill organizer has changed my life. Highly recommend it.",
            likes = 2,
            timeMillis = System.currentTimeMillis() - (5 * 60 * 1000), // 5 minutes ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Frank",
            category = PostCategory.HEALTH_TIPS,
            isPinned = true
        )
    )

    init {
        _posts.value = initialPosts
    }

    fun toggleLike(postId: String) {
        _posts.update { currentList ->
            currentList.map { post ->
                if (post.id == postId) {
                    val newLiked = !post.isLiked
                    val newLikeCount = if (newLiked) post.likes + 1 else post.likes - 1
                    post.copy(isLiked = newLiked, likes = newLikeCount)
                } else {
                    post
                }
            }
        }
    }

    fun toggleCommentLike(postId: String, commentId: String) {
        _posts.update { currentList ->
            currentList.map { post ->
                if (post.id == postId) {
                    val updatedComments = post.comments.map { comment ->
                        if (comment.id == commentId) {
                            val newLiked = !comment.isLiked
                            val newLikeCount = if (newLiked) comment.likes + 1 else comment.likes - 1
                            comment.copy(isLiked = newLiked, likes = newLikeCount)
                        } else {
                            comment
                        }
                    }.toMutableList()
                    post.copy(comments = updatedComments)
                } else {
                    post
                }
            }
        }
    }

    fun addComment(postId: String, commentText: String) {
        _posts.update { currentList ->
            currentList.map { post ->
                if (post.id == postId) {
                    post.comments.add(
                        CommentData(
                            author = "You",
                            text = commentText,
                            timeMillis = System.currentTimeMillis()
                        )
                    )
                    post
                } else {
                    post
                }
            }
        }
    }

    fun createPost(title: String, body: String, category: PostCategory) {
        val newPost = ForumPost(
            author = "You",
            title = title,
            body = body,
            timeMillis = System.currentTimeMillis(),
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=You",
            category = category
        )
        _posts.update { currentList ->
            val updatedList = currentList.toMutableList()
            updatedList.add(0, newPost)
            updatedList
        }
    }

    fun setSelectedCategory(category: PostCategory?) {
        _selectedCategory.value = category
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleShowArchived() {
        _showArchived.value = !_showArchived.value
    }

    fun togglePinPost(postId: String) {
        _posts.update { currentList ->
            currentList.map { post ->
                if (post.id == postId) {
                    post.copy(isPinned = !post.isPinned)
                } else {
                    post
                }
            }
        }
    }

    fun archivePost(postId: String) {
        _posts.update { currentList ->
            currentList.map { post ->
                if (post.id == postId) {
                    post.copy(isArchived = true)
                } else {
                    post
                }
            }
        }
    }

    fun deletePost(postId: String) {
        _posts.update { currentList ->
            currentList.filter { it.id != postId }
        }
    }

    fun getFilteredPosts(): List<ForumPost> {
        var filteredPosts = _posts.value

        // Filter by category
        _selectedCategory.value?.let { category ->
            filteredPosts = filteredPosts.filter { it.category == category }
        }

        // Filter by search query
        if (_searchQuery.value.isNotBlank()) {
            val query = _searchQuery.value.lowercase()
            filteredPosts = filteredPosts.filter {
                it.title.lowercase().contains(query) ||
                it.body.lowercase().contains(query) ||
                it.author.lowercase().contains(query)
            }
        }

        // Filter archived posts
        if (!_showArchived.value) {
            filteredPosts = filteredPosts.filter { !it.isArchived }
        }

        // Sort by pinned first, then by time
        return filteredPosts.sortedWith(
            compareByDescending<ForumPost> { it.isPinned }
                .thenByDescending { it.timeMillis }
        )
    }

    fun setSelectedDate(date: LocalDate) {
        _selectedDate.value = date
    }

    fun setSelectedView(view: String) {
        _selectedView.value = view
    }

    // Helper function to get the week days for the selected date
    fun getWeekDays(): List<LocalDate> {
        val startOfWeek = selectedDate.value.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        return (0..6).map { startOfWeek.plusDays(it.toLong()) }
    }

    // Helper function to get the month days for the selected date
    fun getMonthDays(): List<Pair<LocalDate, Boolean>> {
        val firstDayOfMonth = selectedDate.value.withDayOfMonth(1)
        val lastDayOfMonth = selectedDate.value.withDayOfMonth(selectedDate.value.lengthOfMonth())
        
        val startDate = firstDayOfMonth.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        val endDate = lastDayOfMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))
        
        val days = mutableListOf<Pair<LocalDate, Boolean>>()
        var currentDate = startDate
        
        while (!currentDate.isAfter(endDate)) {
            days.add(Pair(currentDate, currentDate.month == selectedDate.value.month))
            currentDate = currentDate.plusDays(1)
        }
        
        return days
    }
}
