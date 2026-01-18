package com.example.component_project.screen_design

import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.component_project.R
import com.example.component_project.bottom_nav_bar.Destination

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreenDesign(modifier: Modifier = Modifier, navController: NavController,) {
    val scrollState = rememberScrollState()
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                title = {
                    Text(
                        "Menu",
                        style = TextStyle(
                            fontSize = 20.sp,
                            color = Color(0xFF1C1C1C),
                            fontWeight = FontWeight.Bold,
                        )
                    )
                },
                actions = {
                    OutlinedButton(
                        onClick = {},
                        modifier = modifier.size(height = 32.dp, width = 84.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(
                                    id = R.drawable.language_icon
                                ),
                                contentDescription = "Language",
                                modifier = Modifier.size(height = 12.dp, width = 12.dp)
                            )
                            Spacer(modifier = modifier.width(6.dp))
                            Text("Eng", style = TextStyle(fontSize = 14.sp))
                        }
                    }
                    Spacer(modifier = modifier.width(10.dp))
                }
            )
        },
        containerColor = Color(0xFFEAEEF4)
    ) { padding ->
        Column(
            modifier = modifier
                .padding(padding)
                .verticalScroll(scrollState)
        ) {
            Spacer(modifier = modifier.height(8.dp))
            MainProfilePart(
                isSubTitle = true,
                titleText = "Ratul Ahmed Shafin",
                image = R.drawable.child_image,
                clickFunc = {
                    navController.navigate(Destination.Category_Screen.route)
                }
            )
            Spacer(modifier = modifier.height(8.dp))
            ChildrenProfilePart()
            Spacer(modifier = modifier.height(8.dp))
            Box(
                modifier = modifier
                    .background(color = Color(0xFFFFFFFF))
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .fillMaxWidth()
            ) {
                Column {
                    Card(
                        shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFEAEEF4)
                        ),
                        modifier = modifier
                            .fillMaxWidth()
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .padding(12.dp)
                                .fillMaxWidth()
                        ) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = null,
                                modifier = modifier.size(16.dp),
                                tint = Color(0xFF2F5596)
                            )
                            Spacer(modifier = modifier.width(16.dp))
                            Text(
                                "Add delivery address",
                                style = TextStyle(fontSize = 14.sp, color = Color(0xFF2F5596))
                            )
                        }
                    }
                    Spacer(modifier = modifier.height(16.dp))
                    HorizontalDivider(color = Color(0xFFF5F3F3), thickness = 1.dp)
                    Spacer(modifier = modifier.height(16.dp))
                    MenuInfoCard(
                        image = R.drawable.order_list_icon,
                        titleText = "Order History",
                        isTopTitle = false,
                        isDivider = false,
                    )
                }
            }
            Spacer(modifier = modifier.height(8.dp))
            MainProfilePart(
                isSubTitle = false,
                titleText = "Reward points",
                image = R.drawable.reward_point_icon,
                imageSize = 24,
                clickFunc = {
                    navController.navigate(Destination.Reward_Screen.route)
                }
            )
            Spacer(modifier = modifier.height(8.dp))
            Box(
                modifier = modifier
                    .background(color = Color(0xFFFFFFFF))
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .fillMaxWidth()
            ) {
                Column {
                    MenuInfoCard(
                        image = R.drawable.fb_group_icon,
                        titleText = "Facebook Group",
                        isTopTitle = false,
                        isDivider = true,
                    )
                    MenuInfoCard(
                        image = R.drawable.rate_us_icon,
                        titleText = "Support",
                        isTopTitle = false,
                        isDivider = false,
                    )
                }
            }
            Spacer(modifier = modifier.height(8.dp))
            MainProfilePart(
                isSubTitle = false,
                titleText = "Settings",
                image = R.drawable.setting_icon,
                imageSize = 24,
                clickFunc = {
                    navController.navigate(Destination.Product_Screen.route)
                }
            )
            Spacer(modifier = modifier.height(8.dp))
            Box(
                modifier = modifier
                    .background(color = Color(0xFFFFFFFF))
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .fillMaxWidth()
            ) {
                Column {
                    MenuInfoCard(
                        image = R.drawable.about_icon,
                        titleText = "About us",
                        isTopTitle = true,
                        isDivider = true,
                    )
                    MenuInfoCard(
                        image = R.drawable.privacy_policy_icon,
                        titleText = "Privacy policy",
                        isTopTitle = false,
                        isDivider = true,
                    )
                    MenuInfoCard(
                        image = R.drawable.terms_of_condition_icon,
                        titleText = "Terms of use",
                        isTopTitle = false,
                        isDivider = true,
                    )
                    MenuInfoCard(
                        image = R.drawable.rate_us_icon,
                        titleText = "Rate us",
                        isTopTitle = false,
                        isDivider = false,
                    )
                }
            }
            Spacer(modifier = modifier.height(8.dp))
            Box(
                modifier = modifier
                    .background(color = Color(0xFFFFFFFF))
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .fillMaxWidth()
            ) {
                MenuInfoCard(
                    image = R.drawable.logout_icon,
                    titleText = "Log Out",
                    isTopTitle = false,
                    isDivider = false,
                )
            }
            Spacer(modifier = modifier.height(8.dp))
        }
    }
}

@Composable
fun ChildrenProfilePart(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(color = Color(0xFFFFFFFF))
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .fillMaxWidth()
    ) {
        Column {
            Text(
                "Baby profile",
                style = TextStyle(fontSize = 12.sp, color = Color(0xFF777777))
            )
            Spacer(modifier = modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    painter = painterResource(R.drawable.child_image),
                    contentDescription = null,
                    modifier = modifier
                        .size(40.dp)
                        .clip(shape = CircleShape)
                )
                Spacer(modifier = modifier.width(12.dp))
                Column {
                    Text(
                        "Ratul Ahmed Shafin",
                        style = TextStyle(fontSize = 14.sp, color = Color(0xFF1C1C1C))
                    )
                    Spacer(modifier = modifier.height(8.dp))
                    Text(
                        "1 year 3 months 2 days",
                        style = TextStyle(fontSize = 12.sp, color = Color(0xFF777777))
                    )
                }
                Spacer(modifier = modifier.weight(1f))
                Icon(
                    Icons.Default.ArrowForwardIos,
                    contentDescription = null,
                    tint = Color(0xFF777777),
                    modifier = modifier.size(16.dp)
                )
            }
            Spacer(modifier = modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFF5F3F3), thickness = 1.dp)
            Spacer(modifier = modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.add_icon),
                    contentDescription = null,
                    modifier = modifier.size(28.dp)
                )
                Spacer(modifier = modifier.width(12.dp))
                Text(
                    "Add new child profile or pregnancy due date",
                    style = TextStyle(fontSize = 14.sp, color = Color(0xFF777777))
                )
            }
        }
    }
}

@Composable
fun MenuInfoCard(
    modifier: Modifier = Modifier,
    image: Int,
    titleText: String,
    isTopTitle: Boolean,
    isDivider: Boolean,
) {
    Column {
        if (isTopTitle)
            Text(
                "Baby profile",
                style = TextStyle(fontSize = 12.sp, color = Color(0xFF777777))
            )
        if (isTopTitle)
            Spacer(modifier = modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = null,
                modifier = modifier
                    .size(24.dp)
                    .clip(shape = CircleShape)
            )
            Spacer(modifier = modifier.width(12.dp))
            Text(
                titleText,
                style = TextStyle(fontSize = 14.sp, color = Color(0xFF1C1C1C))
            )
        }
        if (isDivider)
            Spacer(modifier = modifier.height(16.dp))
        if (isDivider)
            HorizontalDivider(color = Color(0xFFF5F3F3), thickness = 1.dp)
        if (isDivider)
            Spacer(modifier = modifier.height(16.dp))
    }
}

@Composable
fun MainProfilePart(
    modifier: Modifier = Modifier,
    isSubTitle: Boolean,
    titleText: String,
    image: Int,
    imageSize: Int? = null,
    clickFunc: (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .background(color = Color(0xFFFFFFFF))
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .fillMaxWidth()
            .clickable(onClick = {
                if (clickFunc != null) {
                    clickFunc()
                } else {
                    null
                }
            })
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = null,
                modifier = modifier
                    .size(imageSize?.dp ?: 40.dp)
                    .clip(shape = CircleShape)
            )
            Spacer(modifier = modifier.width(12.dp))
            Column {
                Text(
                    titleText,
                    style = TextStyle(fontSize = 14.sp, color = Color(0xFF1C1C1C))
                )
                if (isSubTitle)
                    Spacer(modifier = modifier.height(8.dp))
                if (isSubTitle)
                    Text(
                        "View your profile",
                        style = TextStyle(fontSize = 12.sp, color = Color(0xFF777777))
                    )
            }
            Spacer(modifier = modifier.weight(1f))
            Icon(
                Icons.Default.ArrowForwardIos,
                contentDescription = null,
                tint = Color(0xFF777777),
                modifier = modifier.size(16.dp)
            )
        }
    }
}