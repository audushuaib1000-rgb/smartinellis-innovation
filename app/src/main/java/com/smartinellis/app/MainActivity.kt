package com.smartinellis.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.parseColor("#0A1A33")
        window.navigationBarColor = android.graphics.Color.parseColor("#0A1A33")
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Lime,
                    background = Navy,
                    surface = NavyCard,
                    onPrimary = Navy,
                    onBackground = White,
                    onSurface = White
                )
            ) {
                SmartinellisApp()
            }
        }
    }
}

data class TabItem(val label: String, val icon: ImageVector)

@Composable
fun SmartinellisApp() {
    val tabs = listOf(
        TabItem("Home", Icons.Filled.Home),
        TabItem("Services", Icons.Filled.List),
        TabItem("Pricing", Icons.Filled.Star),
        TabItem("Contact", Icons.Filled.Phone)
    )
    var selectedTab by remember { mutableStateOf(0) }
    var openService by remember { mutableStateOf<ServiceInfo?>(null) }

    BackHandler(enabled = openService != null) { openService = null }

    Scaffold(
        containerColor = Navy,
        bottomBar = {
            Surface(color = NavyDeep, shadowElevation = 12.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    tabs.forEachIndexed { index, tab ->
                        val selected = selectedTab == index
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (selected) Lime.copy(alpha = 0.14f) else Color.Transparent)
                                .clickable {
                                    openService = null
                                    selectedTab = index
                                }
                                .padding(vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label,
                                tint = if (selected) Lime else Muted,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = tab.label,
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = if (selected) Lime else Muted
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            val svc = openService
            if (svc != null) {
                ServiceDetailScreen(service = svc, onBack = { openService = null })
            } else {
                when (selectedTab) {
                    0 -> HomeScreen(
                        onOpenService = { openService = it },
                        onViewAllServices = { selectedTab = 1 },
                        onViewPricing = { selectedTab = 2 },
                        onContact = { selectedTab = 3 }
                    )
                    1 -> ServicesScreen(onOpenService = { openService = it })
                    2 -> PricingScreen()
                    else -> ContactScreen()
                }
            }
        }
    }
}
