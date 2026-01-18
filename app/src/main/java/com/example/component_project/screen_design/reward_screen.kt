package com.example.component_project.screen_design

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.component_project.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardScreen(modifier: Modifier = Modifier, navController: NavController) {
    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    Scaffold(
        containerColor = Color(0xFFEAEEF4),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFFFFF)
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = Color(0xFF1C1C1C),
                            modifier = modifier.size(24.dp)
                        )
                    }
                },
                actions = {
                    Image(
                        painter = painterResource(R.drawable.faq_icon),
                        contentDescription = null,
                        modifier = modifier.size(24.dp)
                    )
                    Spacer(modifier = modifier.width(16.dp))
                },
                title = {
                    Text(
                        "Reward Point", style = TextStyle(
                            fontSize = 20.sp,
                            color = Color(0xFF1C1C1C),
                            fontWeight = FontWeight.Bold,
                        )
                    )
                },
            )
        }
    ) { padding ->
        Column(modifier = modifier.padding(padding)) {
            BannerContentPart()
            OfferHistoryEarnPart()
            Box(
                modifier = modifier
                    .background(color = Color(0xFFFFFFFF))
                    .fillMaxWidth()
            ) {
                Column {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFFFFF)
                        ),
                        shape = RoundedCornerShape(100.dp),
                        border = BorderStroke(
                            width = 1.dp, color = Color(0xFFEAEEF4)
                        ),
                        modifier = modifier.padding(horizontal = 12.dp, vertical = 16.dp)
                    ) {
                        PrimaryTabRow(
                            selectedTabIndex = 0,
                            containerColor = Color(0xFFFFFFFF),
                            modifier = modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            divider = { },
                            indicator = {}
                        ) {
                            val tabTitle = listOf<String>("All Time", "This Month", "This Year")
                            tabTitle.forEachIndexed { index, title ->
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (selectedTabIndex == index) Color(
                                            0xFF2F5596
                                        ) else Color.Transparent
                                    ),
                                    shape = RoundedCornerShape(if (selectedTabIndex == index) 100.dp else 0.dp),
                                ) {
                                    Tab(selected = selectedTabIndex == index, onClick = {
                                        selectedTabIndex = index
                                    }) {
                                        Text(
                                            title,
                                            style = TextStyle(
                                                color = if (selectedTabIndex == index) Color.White else Color.Black,
                                                fontSize = 12.sp
                                            ),
                                            modifier = modifier.padding(
                                                horizontal = 20.dp,
                                                vertical = 6.dp
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = modifier.height(28.dp))
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3)
                    ) {
                        items(3) { item ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box {
                                    Image(
                                        painter = painterResource(R.drawable.child_image),
                                        contentDescription = null,
                                        modifier = modifier
                                            .size(58.dp)
                                            .clip(shape = CircleShape)
                                    )
                                    Card(
                                        shape = CircleShape,
                                        modifier = modifier
                                            .size(16.dp)
                                            .align(Alignment.BottomCenter)
                                            .offset(y = 6.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color(0xFF2F5596),
                                        ),
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = modifier
                                                .fillMaxSize()
                                        ) {
                                            Text(
                                                "1",
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 12.sp,
                                                    color = Color.White
                                                )
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = modifier.height(8.dp))
                                Text(
                                    "MR Mostakim",
                                    style = TextStyle(
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color.Black
                                    )
                                )
                                Spacer(modifier = modifier.height(8.dp))
                                Text(
                                    "MR Mostakim",
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF777777)
                                    )
                                )
                            }
                        }
                    }
                    Spacer(modifier = modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun BannerContentPart(modifier: Modifier = Modifier) {
    Box(contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(R.drawable.reward_point_banner),
            contentDescription = null,
            modifier = modifier.fillMaxWidth()
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "Available Reward point",
                style = TextStyle(fontSize = 14.sp, color = Color(0xFFFFFFFF))
            )
            Spacer(modifier = modifier.height(12.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.reward_point_icon),
                    contentDescription = null,
                    modifier = modifier.size(24.dp)
                )
                Spacer(modifier = modifier.width(8.dp))
                Text(
                    "300",
                    style = TextStyle(
                        fontSize = 38.sp,
                        color = Color(0xFFFFFFFF),
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
        }
    }
}

@Composable
fun OfferHistoryEarnPart(modifier: Modifier = Modifier) {
    val menuList = listOf<MenuItem>(
        MenuItem("Offers", R.drawable.offer_icon),
        MenuItem("Point History", R.drawable.point_history),
        MenuItem("Earn Point", R.drawable.leaderboard),
    )
    Box(
        modifier = modifier
            .background(color = Color(0xFFFFFFFF))
            .fillMaxWidth()
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = modifier.padding(horizontal = 12.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(menuList) { item ->
                Card(
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(width = 1.dp, color = Color(0xFFd5ddea)),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFFFFF),
                    ),
                    modifier = modifier.size(height = 95.dp, width = 106.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = modifier.fillMaxSize()
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(
                                    0xFFEAEEF4
                                )
                            ),
                            shape = CircleShape,
                            modifier = modifier
                                .size(36.dp)
                        ) {
                            Box(
                                modifier = modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = null,
                                    modifier = modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = modifier.height(8.dp))
                        Text(
                            item.title,
                            style = TextStyle(fontSize = 12.sp, color = Color(0xFF1C1C1C))
                        )
                    }
                }
            }
        }
    }
}

data class MenuItem(
    val title: String,
    val icon: Int,
)
