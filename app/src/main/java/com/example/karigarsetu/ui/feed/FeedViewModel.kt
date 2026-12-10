package com.example.karigarsetu.ui.feed

import android.util.Log
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karigarsetu.data.model.Post
import com.example.karigarsetu.data.repository.FeedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface FeedState {
    data object Loading : FeedState
    data class Success(val posts: List<Post>) : FeedState
    data class Error(val message: String) : FeedState

}

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val feedRepository: FeedRepository
) : ViewModel() {
    private val _feedState = MutableStateFlow<FeedState>(FeedState.Loading)
    val feedState: StateFlow<FeedState> = _feedState.asStateFlow()

    init {
        getFeed()
    }

    fun getFeed() {
        viewModelScope.launch {
            _feedState.value = FeedState.Loading
            val result = feedRepository.getFeed(10)


            result
                .onSuccess { posts ->
                    Log.d("FeedTest", "SUCCESS: ${posts.size} posts")
                    posts.forEach {
                        Log.d(
                            "FeedTest",
                            "id = ${it.postId} artisan = ${it.artisanName} time = ${it.timestamp.toDate()}"
                        )
                    }
                }
                .onFailure { e ->
                    Log.d("FeedTest", "ERROR: ${e.message}")
                }

            if (result.isSuccess) {
                val posts = result.getOrNull()
                if (posts != null) {
                    _feedState.value = FeedState.Success(posts)
                }
            } else {
                _feedState.value =
                    FeedState.Error(result.exceptionOrNull()?.message ?: "Couldn’t load posts")

            }
        }
    }
}

