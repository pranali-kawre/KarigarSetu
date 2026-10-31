package com.example.karigarsetu.ui.onboarding

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.karigarsetu.R
import com.example.karigarsetu.data.model.UserRole
import com.example.karigarsetu.ui.theme.AccentO
import com.example.karigarsetu.ui.theme.AccentX
import com.example.karigarsetu.ui.theme.Background
import com.example.karigarsetu.ui.theme.Indigo
import com.example.karigarsetu.ui.theme.KarigarSetuTheme
import com.example.karigarsetu.ui.theme.SurfaceLight
import com.example.karigarsetu.ui.theme.Terracotta

@Composable
fun RoleSelectionScreen(
    onRoleChoosen: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    RoleSelectionContent(
        onArtisanClick = {
            viewModel.selectRole(UserRole.ARTISAN)
            onRoleChoosen()
        },
        onBuyerClick = {
            viewModel.selectRole(UserRole.BUYER)
            onRoleChoosen()
        },
        onGuestClick = {
            viewModel.selectRole(UserRole.GUEST)
            onRoleChoosen()
        }
    )
}

@Composable
fun RoleSelectionContent(
    onArtisanClick: () -> Unit,
    onBuyerClick: () -> Unit,
    onGuestClick: () -> Unit
){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 26.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = stringResource(R.string.sub_title),
                style = MaterialTheme.typography.titleSmall,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = stringResource(R.string.choice),
                style = MaterialTheme.typography.titleSmall,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(40.dp))

            SelectionButton(
                title = "I AM AN ARTISAN / CREATOR",
                subtitle = "Showcase your handmade products" +
                        "Share workshop videos & craft photos" +
                        "Connect with fellow artisans" +
                        "Direct inquiries from buyers.\n"+

                        "\n[Continue as Artisan ->]",
                accentColor = AccentX,
                onClick = {
                    onArtisanClick()
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            SelectionButton(
                title = "I AM AN BUYER / EXPLORER",
                subtitle = "Discover authentic handmade goods" +
                        "Watch behind-the-scenes craft stories" +
                        "Buy directly from Local makers" +
                        "Support traditional art forms.\n"+
                        "\n[Explore as Buyer ->]",
                accentColor = AccentO,
                onClick = {
                    onBuyerClick()
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            SelectionButton(
                title = "Guest",
                subtitle = "Continue as a Guest",
                accentColor = Color.White,
                onClick = {
                    onGuestClick()
                }
            )
        }
    }

}

@Composable
private fun SelectionButton(
    title: String,
    subtitle: String,
    accentColor: Color,
    onClick: () -> Unit
){
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.90f else 1f,
        animationSpec = tween(200),
        label = "button_scale"
    )
  Card(
      modifier = Modifier
          .fillMaxWidth()
          .scale(scale),
      onClick = onClick,
      shape = RoundedCornerShape(5.dp),
      colors = CardDefaults.cardColors(
          containerColor = Indigo
      ),
      elevation = CardDefaults.cardElevation(
          defaultElevation = 5.dp
      )
  ){
      Row(
          modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp),
          verticalAlignment = Alignment.CenterVertically

      ) {
          Column (
              modifier = Modifier.weight(1f)

          ) {
              Text(
                  text = title,
                  style = MaterialTheme.typography.titleMedium,
                  fontSize = 20.sp,
                  fontWeight = FontWeight.Bold,
                  color = Terracotta
              )
              Spacer(modifier = Modifier.height(20.dp))
              Text(
                  text = subtitle,
                  style = MaterialTheme.typography.titleSmall,
                  fontSize = 16.sp,
                  fontWeight = FontWeight.Medium,
                  color = MaterialTheme.colorScheme.secondary
              )

          }
      }
  }
}

@Preview(showBackground = true)
@Composable
fun RoleSelectionScreenPreview(){
    KarigarSetuTheme() {
        RoleSelectionContent(onArtisanClick = {}, onBuyerClick = {}, onGuestClick = {})
    }
}