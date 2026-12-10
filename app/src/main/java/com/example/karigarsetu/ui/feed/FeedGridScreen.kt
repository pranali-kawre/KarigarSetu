package com.example.karigarsetu.ui.feed

import android.text.format.DateUtils
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Comment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.karigarsetu.R
import com.example.karigarsetu.data.model.Post
import com.example.karigarsetu.ui.theme.KarigarSetuTheme
import com.google.firebase.Timestamp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedGridScreen(
    viewModel: FeedViewModel = hiltViewModel()
) {
    val uiState by viewModel.feedState.collectAsStateWithLifecycle()

//    LaunchedEffect(Unit) {
//        viewModel.loadFeed()
//    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "KarigarSetu") },
            )
        }) { innerPadding ->
        when (val feedState = uiState) {
            is FeedState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center

                ) {
                    CircularProgressIndicator()
                }
            }

            is FeedState.Success -> {
                //feedState.posts(posts:List<Post>)
                if (feedState.posts.isEmpty()){
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "No posts yet")
                    }
                }
                else{
                    FeedGridContent(
                        modifier = Modifier.padding(innerPadding), posts = feedState.posts
                    )
                }

            }

            is FeedState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = feedState.message)

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(onClick = { viewModel.getFeed() }) {
                            Text(text = "Retry")

                        }
                    }
                }
            }
        }

    }
}


@Composable
fun FeedGridContent(
    modifier: Modifier = Modifier, posts: List<Post>
) {

    LazyColumn(modifier) {
        items(posts, key = { post -> post.postId }) {
            post ->
            FeedGridItem(post = post)
        }
    }
}


@Composable
fun FeedGridItem(
    post: Post, modifier: Modifier = Modifier

) {
    Card(
        modifier = modifier
            .padding(8.dp)
            .semantics { isTraversalGroup = true }

    ) {
        Column(
            modifier = Modifier.padding(8.dp)

        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.image1),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(8.dp)
                        .clip(CircleShape)
                        .size(40.dp)
                )

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.Start

                ) {
                    Text(text = post.artisanName)
                    Text(text = post.location)
                    Text(text = DateUtils.getRelativeTimeSpanString(
                        post.timestamp.toDate().time,
                        System.currentTimeMillis(),
                        DateUtils.MINUTE_IN_MILLIS).toString())
                }
            }

            Box(
                modifier = Modifier.padding(8.dp)
                    .fillMaxWidth()

            ) {
                Image(
                    painter = painterResource(id = R.drawable.image2), contentDescription = null

                )

            }

            Text(text = post.caption)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Favorite, contentDescription = "Like"
                        )

                    }
                    Spacer(modifier = Modifier.weight(0.5f))
                    Text(post.likeCount.toString())
                }
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Comment,
                            contentDescription = "Comment"
                        )

                    }
                    Spacer(modifier = Modifier.weight(0.5f))
                    Text(post.commentCount.toString())
                }
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Share, contentDescription = "Share"

                        )
                    }
                    Spacer(modifier = Modifier.weight(0.5f))
                    Text(text = "Share")
                }
            }
        }
    }
}
private fun Timestamp(
    timestamp: Long,
    now: Long = System.currentTimeMillis(),
    minResolution: Long = DateUtils.MINUTE_IN_MILLIS,
    flags: Int = DateUtils.FORMAT_ABBREV_RELATIVE
): CharSequence{
    return DateUtils.getRelativeTimeSpanString(timestamp, now, minResolution, flags)


}

private val samplePosts = listOf(
    Post(
        postId = "preview_1",
        artisanName = "Ramesh Prajapati",
        artisanId = "demo_ramesh",
        caption = "Testing a new natural glaze on chai kulhads.",
        artisanAvatarUrl = "https://picsum.photos/seed/av1/200/200",
        location = "Khurja, Uttar Pradesh",
        mediaUrl = "https://picsum.photos/seed/pottery1/600/600",
        timestamp = Timestamp.now(),
        likeCount = 10,
        commentCount = 5
    ),
    Post(
        postId = "preview_2",
        artisanName = "Meena Devi",
        artisanId = "demo_meena",
        caption = "Finished this fish-motif wall painting using natural pigments on handmade paper.",
        artisanAvatarUrl = "https://picsum.photos/seed/av2/200/200",
        location = "Madhubani, Bihar",
        mediaUrl = "https://picsum.photos/seed/wallart1/600/600",
        timestamp = Timestamp(Date(System.currentTimeMillis() - 60 * 60 * 1000)),
        likeCount = 81,
        commentCount = 49
    ),
    Post(
        postId = "preview_3",
        artisanName = "Sitara Begum",
        artisanId = "demo_sitara",
        caption = "Three generations of my family have woven Chanderi silk on this loom. This sari took nineteen days from the first thread to the last, and every border motif is drawn from memory. It will be ready to ship next week.",
        artisanAvatarUrl = "https://picsum.photos/seed/av3/200/200",
        location = "Chanderi, Madhya Pradesh",
        mediaUrl = "https://picsum.photos/seed/weaving1/600/600",
        timestamp = Timestamp(Date(System.currentTimeMillis() - 2 * 60 * 60 * 1000)),
        likeCount = 104,
        commentCount = 19
    )
)


@Preview(showBackground = true)
@Composable
fun FeedGridScreenPreview() {
    KarigarSetuTheme {
        FeedGridContent(
            posts =
                samplePosts

        )
    }
}