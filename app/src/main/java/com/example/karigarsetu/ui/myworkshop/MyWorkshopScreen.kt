package com.example.karigarsetu.ui.myworkshop

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TabRow
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.karigarsetu.data.model.Post
import com.example.karigarsetu.data.model.Product
import com.example.karigarsetu.data.model.UserProfile
import coil3.compose.AsyncImage
import com.google.firebase.Timestamp
import java.util.Date
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.karigarsetu.R
import androidx.compose.runtime.setValue
import androidx.compose.material3.Tab
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun MyWorkshopScreen(
    navController: NavController, viewModel: MyWorkshopViewModel = hiltViewModel()
) {
    val uiState = viewModel.myWorkShopUiState.collectAsStateWithLifecycle()

    Scaffold() { innerPadding ->
        when (val state = uiState.value) {
            is MyWorkshopUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center

                ) {
                    CircularProgressIndicator()
                }
            }

            is MyWorkshopUiState.Success -> {
                MyWorkshopContent(
                    modifier = Modifier.padding(innerPadding),
                    profile = state.profile,
                    products = state.products,
                    posts = state.posts
                )

            }

            is MyWorkshopUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Error: ${state.message}")
                }

            }
        }
    }


}

@Composable
fun MyWorkshopContent(
    profile: UserProfile, products: List<Product>, posts: List<Post>, modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        ProfileHeader(profile = profile, isOwner = true)
        var selectedTab by remember { mutableStateOf(0) }

        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text(text = "Products") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text(text = "Craft Videos") }
            )
        }
        when (selectedTab) {
            0 -> ProductGrid(products = products, modifier = Modifier.weight(1f))
            1 -> PostGrid(
                posts = posts, modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
        }
    }
}

@Composable
fun ProductCard(product: Product, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
    ) {
        Column() {
            AsyncImage(
                model = product.mediaUrl,
                contentDescription = "Product image",
                placeholder = painterResource(R.drawable.ic_launcher_background),
                error = painterResource(R.drawable.ic_launcher_foreground),
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)

            )
            Text(
                text = product.productName,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = "₹${product.price}",
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun ProductGrid(products: List<Product>, modifier: Modifier = Modifier) {
    if (products.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "No products yet")
        }

    } else {
        LazyVerticalGrid(
            columns = androidx.compose.foundation.lazy.grid.GridCells.Fixed(2),
            modifier = modifier,
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products, key = { it.productId }) { product ->
                ProductCard(product = product)
            }
        }
    }
}

@Composable
fun PostGrid(posts: List<Post>, modifier: Modifier = Modifier) {
    if (posts.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "No posts yet")
        }
    } else {
        LazyVerticalGrid(
            columns = androidx.compose.foundation.lazy.grid.GridCells.Fixed(3),
            modifier = modifier,
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            items(posts, key = { it.postId }) { post ->
                AsyncImage(
                    model = post.mediaUrl,
                    contentDescription = "Post image",
                    placeholder = painterResource(R.drawable.ic_launcher_background),
                    error = painterResource(R.drawable.ic_launcher_foreground),
                    contentScale = ContentScale.Crop,
                    modifier = modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)

                )
            }
        }
    }
}

@Composable
fun ProfileHeader(
    profile: UserProfile,
    isOwner: Boolean = false,
    onEditProfile: () -> Unit = {},
    onAddProduct: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    Column(
        modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = profile.avatarImage,
            contentDescription = "Avatar Image",
            placeholder = painterResource(R.drawable.ic_launcher_background),
            error = painterResource(R.drawable.ic_launcher_foreground),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .clip(CircleShape)
                .size(60.dp)
                .align(Alignment.CenterHorizontally)
                .padding(5.dp)
        )

        Text(
            text = "${profile.userName}",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Location: ${profile.location}",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Text(
            text = "${profile.bio}",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        if (!isOwner) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly

            ) {

                IconButton(
                    onClick = {
                        val intent = Intent(
                            Intent.ACTION_DIAL,
                            android.net.Uri.parse("tel:${profile.phoneNumber}")
                        )
                        try {
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }

                    }) {
                    Icon(
                        imageVector = Icons.Default.Call, contentDescription = "Call"
                    )
                }

                IconButton(
                    onClick = {
                        val intent = Intent(
                            Intent.ACTION_SENDTO,
                            android.net.Uri.parse("mailto:${profile.email}")
                        )
                        if (profile.phoneNumber.isNotBlank()) {
                            try {
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }

                        }

                    }) {
                    Icon(
                        imageVector = Icons.Default.Mail, contentDescription = "Email"
                    )
                }

                IconButton(
                    onClick = {
                        val digits = profile.phoneNumber.orEmpty().filter { it.isDigit() }
                        val intent = Intent(
                            Intent.ACTION_VIEW, android.net.Uri.parse("https://wa.me/$digits")
                        )
                        if (digits.isNotEmpty()) {
                            try {
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }

                    }) {
                    Icon(
                        imageVector = Icons.Default.Whatsapp,
                        contentDescription = "WhatsApp Inquiry"
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OutlinedButton(
                    onClick = onEditProfile
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Profile"
                    )
                }
                OutlinedButton(
                    onClick = onAddProduct

                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Product"

                    )
                }
            }
        }
    }
        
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
    ), Post(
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
    )
)
private val sampleProducts = listOf(
    Product(
        artisanId = "P1",
        artisanName = "Ramesh Prajapati",
        call = 1234567890,
        category = "Cat1",
        description = "Testing a new natural glaze on chai kulhads.",
        deliveryAvailable = true,
        mediaUrl = "https://picsum.photos/seed/pottery1/600/600",
        price = 100.0,
        productName = "Pottery Set",
        productId = "P1"

    ),
    Product(
        artisanId = "P2",
        artisanName = "Ramesh Prajapati",
        call = 1234567890,
        category = "Cat1",
        description = "Testing a new natural glaze on chai kulhads.",
        deliveryAvailable = true,
        mediaUrl = "https://picsum.photos/seed/pottery1/600/600",
        price = 100.0,
        productName = "Pottery Set",
        productId = "P1"

    )
)

@Preview(showBackground = true)
@Composable
fun MyWorkshopContentPreview() {

    MyWorkshopContent(
        profile = UserProfile(
            userId = "demo_user", userName = "Pranali", location = "Pune"

        ), products = sampleProducts, posts = samplePosts
    )
}

