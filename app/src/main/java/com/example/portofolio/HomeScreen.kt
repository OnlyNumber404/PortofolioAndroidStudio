package com.example.portofolio

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    navController: NavController? = null,
    profile: ProfileData = ProfileData(),
    onContactClick: () -> Unit = { navController?.navigate("Contact") },
    onWorkClick: () -> Unit = { navController?.navigate("Work") },
    onAboutClick: () -> Unit = { navController?.navigate("About") },
    onLocationClick: () -> Unit = { navController?.navigate("Location") }
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp),
                drawerContainerColor = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .padding(24.dp)
                ) {
                    // Drawer Header
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF0061FF).copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.charimage),
                                contentDescription = "Profile",
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = profile.name,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E293B)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = profile.role,
                                fontSize = 13.sp,
                                color = Color(0xFF64748B)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    HorizontalDivider(color = Color(0xFFE2E8F0))
                    Spacer(modifier = Modifier.height(16.dp))

                    // Drawer Menu Items
                    DrawerMenuItem(
                        icon = Icons.Outlined.Badge,
                        title = "About Me",
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController?.navigate("About")
                        }
                    )
                    DrawerMenuItem(
                        icon = Icons.Outlined.WorkOutline,
                        title = "Know My Work",
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController?.navigate("Work")
                        }
                    )
                    DrawerMenuItem(
                        icon = Icons.Outlined.LocationOn,
                        title = "Where I Am",
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController?.navigate("Location")
                        }
                    )
                    DrawerMenuItem(
                        icon = Icons.Outlined.Email,
                        title = "Contact Me",
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController?.navigate("Contact")
                        }
                    )
                }
            }
        }
    ) {
//        Gradient color
        val backgroundBrush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF0061FF), // Soft Blue
                Color(0xFF30A8FF), // Soft transition
                Color(0xFF60EFFF)  // Light pastel blue
            )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundBrush)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(top = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    // Custom 2-bar menu icon
                    Column(
                        modifier = Modifier
                            .clickable(onClick = { scope.launch { drawerState.open() } })
                            .padding(vertical = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(3.dp)
                                .background(Color.White, RoundedCornerShape(2.dp))
                        )
                        Box(
                            modifier = Modifier
                                .width(13.dp)
                                .height(3.dp)
                                .background(Color.White, RoundedCornerShape(2.dp))
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    Text(
                        text = profile.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = profile.role,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.White
                    )
                }

                // Character Avatar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.charimage),
                        contentDescription = "Character Avatar",
                        modifier = Modifier
                            .fillMaxWidth(0.92f)
                            .fillMaxHeight()
                            .offset(y = 28.dp),
                        alignment = Alignment.BottomCenter,
                        contentScale = ContentScale.FillWidth
                    )
                }

                // Bottom White Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                    color = Color.White,
                    shadowElevation = 10.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp, bottom = 32.dp)
                    ) {
                        // Top row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Can I help you?",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = Color(0xFF94A3B8)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Let's work?",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B)
                                )
                            }

                            Button(
                                onClick = onContactClick,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFF4BE38)
                                ),
                                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 11.dp)
                            ) {
                                Text(
                                    text = "Contact me",
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(22.dp))

                        // Row of Action Cards
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(horizontal = 24.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            ActionCard(
                                backgroundColor = Color(0xFFF70063),
                                icon = Icons.Outlined.WorkOutline,
                                title = "know my work",
                                onClick = onWorkClick
                            )

                            ActionCard(
                                backgroundColor = Color(0xFF56C4CF),
                                icon = Icons.Outlined.Badge,
                                title = "aboutme",
                                onClick = onAboutClick
                            )

                            ActionCard(
                                backgroundColor = Color(0xFF91A0F8),
                                icon = Icons.Outlined.LocationOn,
                                title = "where i am",
                                onClick = onLocationClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Color(0xFF0061FF),
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1E293B)
        )
    }
}

@Composable
fun ActionCard(
    backgroundColor: Color,
    icon: ImageVector,
    title: String,
    onClick: () -> Unit = {}
) {

    val mutableInteractionSource = remember {
        MutableInteractionSource()
    }

    val pressed = mutableInteractionSource.collectIsPressedAsState()
    val elevation = animateDpAsState(
        targetValue = if (pressed.value) 24.dp else 6.dp,
        label = "elevation"
    )

    val scale = animateFloatAsState(
        targetValue = if (pressed.value) 0.94f else 1f,
        label = "scale"
    )

    val cardShape = RoundedCornerShape(22.dp)
    
    Box(
        modifier = Modifier
            .size(width = 124.dp, height = 124.dp)
            .clip(RoundedCornerShape(22.dp))
            .graphicsLayer{
                this.shadowElevation = elevation.value.toPx()
                this.shape = cardShape
                this.clip = true
                this.scaleX = scale.value
                this.scaleY = scale.value
            }
            .background(backgroundColor)
            .clickable(interactionSource = mutableInteractionSource, indication = null, onClick = onClick)
            .padding(18.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color.White,
                modifier = Modifier.size(26.dp)
            )

            Text(
                text = title,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 19.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
