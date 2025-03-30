package com.example.medimate.ui.socials

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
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
    val profileImageUrl: String = ""
)

data class CommentData(
    val id: String = UUID.randomUUID().toString(),
    val author: String,
    val text: String,
    val timeMillis: Long,
    var likes: Int = 0,
    var isLiked: Boolean = false
)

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

    // Sample posts to ensure scrolling
    private val initialPosts = listOf(
        ForumPost(
            author = "Alice",
            title = "What are the side effects of medication X?",
            body = "I've been taking medication X for a week and I'm not sure what to expect...",
            likes = 5,
            timeMillis = System.currentTimeMillis() - (2 * 60 * 60 * 1000), // 2 hours ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Alice"
        ),
        ForumPost(
            author = "Bob",
            title = "How do you manage multiple medications?",
            body = "I have 3 different pills per day. Any tips on organizing them?",
            likes = 2,
            timeMillis = System.currentTimeMillis() - (45 * 60 * 1000), // 45 minutes ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Bob"
        ),
        ForumPost(
            author = "Charlie",
            title = "Struggling with side effects",
            body = "Sometimes my medication upsets my stomach. Any safe remedies?",
            likes = 0,
            timeMillis = System.currentTimeMillis() - (3 * 60 * 60 * 1000), // 3 hours ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Charlie"
        ),
        ForumPost(
            author = "Dana",
            title = "Best time to take vitamins?",
            body = "Morning, afternoon, or night? My schedule is hectic!",
            likes = 1,
            timeMillis = System.currentTimeMillis() - (90 * 60 * 1000), // 1.5 hours ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Dana"
        ),
        ForumPost(
            author = "Evelyn",
            title = "Need advice on medication routine",
            body = "I'm new to this. I'd love some advice on building a daily habit.",
            likes = 3,
            timeMillis = System.currentTimeMillis() - (10 * 60 * 1000), // 10 minutes ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Evelyn"
        ),
        ForumPost(
            author = "Frank",
            title = "Sharing a quick tip!",
            body = "Using a pill organizer has changed my life. Highly recommend it.",
            likes = 2,
            timeMillis = System.currentTimeMillis() - (5 * 60 * 1000), // 5 minutes ago
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=Frank"
        )
    )

    // We store them in a MutableList so we can easily update
    private val _posts = MutableStateFlow(initialPosts.toMutableList())
    val posts: StateFlow<List<ForumPost>> = _posts.asStateFlow()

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
            }.toMutableList()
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
            }.toMutableList()
        }
    }

    fun createPost(title: String, body: String) {
        val newPost = ForumPost(
            author = "You",
            title = title,
            body = body,
            timeMillis = System.currentTimeMillis(),
            profileImageUrl = "https://api.dicebear.com/6.x/adventurer/svg?seed=You"
        )
        // Return a MutableList, not just a List
        _posts.update { currentList ->
            val updatedList = currentList.toMutableList()
            // Insert at index 0 so it appears at the top
            updatedList.add(0, newPost)
            updatedList
        }
    }
}
