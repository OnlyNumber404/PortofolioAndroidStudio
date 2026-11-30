package com.example.portofolio

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Computer
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material.icons.outlined.Web
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun WorkScreen(
    navController: NavController? = null,
    profile: ProfileData = ProfileData()
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF70063))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(top = 16.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.3f))
                        .clickable { navController?.popBackStack() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "My GitHub Repositories",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bottom White Card Container
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                color = Color.White,
                shadowElevation = 10.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 28.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // 1. Website-Builder-With-AI-Vibe-Code-
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/Website-Builder-With-AI-Vibe-Code-",
                        icon = Icons.Outlined.SmartToy,
                        title = "NexaWeb.ai Website Builder",
                        category = "AI & Web Tools",
                        description = "An AI-powered website builder and freeform visual canvas platform built with Next.js, TypeScript, and Gemini AI for MSMEs and creators.",
                        techStack = "Next.js, TypeScript, Tailwind, Gemini AI"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 2. SistemBroadcastWhastApp---Vibe-Code
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/SistemBroadcastWhastApp---Vibe-Code",
                        icon = Icons.Outlined.Computer,
                        title = "WhatsApp Broadcast Pro",
                        category = "Full-Stack Automation",
                        description = "Full-stack Node.js web application for automated WhatsApp broadcasting using Excel/CSV contact lists, QR pairing, and real-time Socket.IO logs.",
                        techStack = "Node.js, Express, Socket.IO, whatsapp-web.js"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 3. ProjectWeb
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/ProjectWeb",
                        icon = Icons.Outlined.Web,
                        title = "Portfolio V1",
                        category = "Portfolio Web",
                        description = "Personal portfolio website designed to showcase background, developer skills, and projects with interactive sections.",
                        techStack = "React.js, Tailwind CSS, Vite"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 4. Learn-API-Weather-Web
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/Learn-API-Weather-Web",
                        icon = Icons.Outlined.Web,
                        title = "Weather Dashboard",
                        category = "Web Development",
                        description = "A weather dashboard built to check real-time weather conditions in your city using the OpenWeatherMap API.",
                        techStack = "React.js, Tailwind CSS, Vite, Weather API"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 5. MiniERP
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/MiniERP",
                        icon = Icons.Outlined.Computer,
                        title = "MiniERP",
                        category = "Financial Systems",
                        description = "A web-based system designed to help users manage transactions, track income/expenses, and evaluate assets using dynamic analytics.",
                        techStack = "Laravel, Tailwind CSS, Chart.js, Vite"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 6. HLGYM
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/HLGYM",
                        icon = Icons.Outlined.PhoneAndroid,
                        title = "HLGYM Membership App",
                        category = "Desktop Application",
                        description = "Membership application based on WinForms, built using Visual Studio Code with the Visual Basic programming language.",
                        techStack = "Visual Basic .NET, WinForms"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 7. website-personal
                    ProjectCard(
                        link = "https://github.com/OnlyNumber404/website-personal",
                        icon = Icons.Outlined.Code,
                        title = "Personal Website Learning",
                        category = "Learning Project",
                        description = "Personal website created while learning fundamental HTML & CSS concepts.",
                        techStack = "HTML, CSS"
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun ProjectCard(
    link: String,
    icon: ImageVector,
    title: String,
    category: String,
    description: String,
    techStack: String
) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                context.startActivity(intent)
            },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF70063).copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = Color(0xFFF70063),
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = category,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFF70063)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = description,
                fontSize = 14.sp,
                color = Color(0xFF64748B),
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFE2E8F0).copy(alpha = 0.5f)
            ) {
                Text(
                    text = techStack,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF475569),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkScreenPreview() {
    WorkScreen()
}
