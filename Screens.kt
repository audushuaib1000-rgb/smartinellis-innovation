package com.smartinellis.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val HeroGradient = Brush.linearGradient(listOf(Color(0xFF1A3A63), Color(0xFF0D2342)))
val AccentGradient = Brush.linearGradient(listOf(Lime, Teal))

@Composable
fun SectionTag(text: String) {
    Text(
        text = text.uppercase(),
        color = Teal,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 2.sp
    )
}

@Composable
fun LimeButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier.fillMaxWidth()) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Navy),
        shape = RoundedCornerShape(50),
        contentPadding = PaddingValues(vertical = 15.dp, horizontal = 24.dp),
        modifier = modifier
    ) {
        Text(text, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
fun OutlineButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier.fillMaxWidth()) {
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(1.5.dp, Lime.copy(alpha = 0.6f)),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Lime),
        shape = RoundedCornerShape(50),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 24.dp),
        modifier = modifier
    ) {
        Text(text, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
    }
}

@Composable
fun SurfaceCard(
    borderColor: Color = NavyBorder,
    background: Brush = Brush.linearGradient(listOf(NavyCard, NavyDeep)),
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, borderColor),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .background(background)
                .padding(20.dp),
            content = content
        )
    }
}

// ---------------- HOME ----------------
@Composable
fun HomeScreen(
    onOpenService: (ServiceInfo) -> Unit,
    onViewAllServices: () -> Unit,
    onViewPricing: () -> Unit,
    onContact: () -> Unit
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(AccentGradient),
                contentAlignment = Alignment.Center
            ) {
                Text("S", color = Navy, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text("SMARTINELLIS", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, letterSpacing = 1.sp)
                Text("INNOVATION · SINCE 2024", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
            }
        }

        Spacer(Modifier.height(22.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(HeroGradient)
                .border(1.dp, Lime.copy(alpha = 0.25f), RoundedCornerShape(26.dp))
                .padding(26.dp)
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Lime.copy(alpha = 0.15f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("• Virtual Support from Nigeria", color = Lime, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.height(18.dp))
                Text("Transforming Your", fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, color = White, lineHeight = 36.sp)
                Text("Business, Remotely.", fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, color = Lime, lineHeight = 36.sp)
                Spacer(Modifier.height(14.dp))
                Text(
                    "Professional virtual support — from technical help and data management to research and documentation — so you can focus on growth.",
                    color = Muted, fontSize = 14.sp, lineHeight = 22.sp
                )
                Spacer(Modifier.height(22.dp))
                LimeButton("Chat on WhatsApp", onClick = {
                    openWhatsApp(context, "Hello Smartinellis Innovation! I'd like to discuss support for my business.")
                })
                Spacer(Modifier.height(10.dp))
                OutlineButton("See Pricing", onClick = onViewPricing)
            }
        }

        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf("8" to "Core Services", "24h" to "Fast Response", "100%" to "Remote").forEach { (num, label) ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(num, color = Lime, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                        Text(label, color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center)
                    }
                }
            }
        }

        Spacer(Modifier.height(28.dp))
        SectionTag("What We Do")
        Text("Our Services", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(top = 6.dp, bottom = 14.dp))

        services.take(4).forEach { svc ->
            ServiceRowCard(svc = svc, onClick = { onOpenService(svc) })
            Spacer(Modifier.height(12.dp))
        }

        OutlineButton("View All 8 Services →", onClick = onViewAllServices)
        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(AccentGradient)
                .padding(26.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text("Ready to Scale?", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Let us handle the busywork while you grow. Get a free quote today.",
                    color = Navy.copy(alpha = 0.85f), fontSize = 14.sp, textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(18.dp))
                Button(
                    onClick = onContact,
                    colors = ButtonDefaults.buttonColors(containerColor = Navy, contentColor = White),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("Request a Free Quote", fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun ServiceRowCard(svc: ServiceInfo, onClick: () -> Unit) {
    SurfaceCard(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Lime.copy(alpha = 0.13f)),
                contentAlignment = Alignment.Center
            ) { Text(svc.emoji, fontSize = 24.sp) }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(svc.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, lineHeight = 20.sp)
                Spacer(Modifier.height(4.dp))
                Text(svc.shortDesc, color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
                Spacer(Modifier.height(8.dp))
                Text(svc.priceTag, color = Teal, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Text("›", color = Lime, fontSize = 26.sp, fontWeight = FontWeight.Light)
        }
    }
}

// ---------------- SERVICES ----------------
@Composable
fun ServicesScreen(onOpenService: (ServiceInfo) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        SectionTag("Our Services")
        Text("Virtual Support, Done Right", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(vertical = 6.dp))
        Text("Tap any service to view details, pricing, and request it directly on WhatsApp.", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(18.dp))
        services.forEach { svc ->
            ServiceRowCard(svc = svc, onClick = { onOpenService(svc) })
            Spacer(Modifier.height(14.dp))
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
fun ServiceDetailScreen(service: ServiceInfo, onBack: () -> Unit) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        OutlineButton("← Back to Services", onClick = onBack, modifier = Modifier.width(180.dp))
        Spacer(Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Lime.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center
        ) { Text(service.emoji, fontSize = 36.sp) }
        Spacer(Modifier.height(16.dp))
        Text(service.title, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 32.sp)
        Spacer(Modifier.height(10.dp))
        Text(service.fullDesc, color = Muted, fontSize = 15.sp, lineHeight = 23.sp)

        Spacer(Modifier.height(20.dp))
        SurfaceCard {
            Text("Per-Task Pricing", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(service.perTask, color = Lime, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            Text(service.perTaskNote, color = Teal, fontSize = 13.sp)
        }
        Spacer(Modifier.height(12.dp))
        SurfaceCard {
            Text("Monthly Retainer", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(service.retainer, color = Lime, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
        }

        Spacer(Modifier.height(22.dp))
        Text("What's Included", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(Modifier.height(10.dp))
        SurfaceCard {
            service.highlights.forEach { item ->
                Row(modifier = Modifier.padding(vertical = 5.dp)) {
                    Text("✓", color = Lime, fontWeight = FontWeight.Bold, modifier = Modifier.width(24.dp))
                    Text(item, fontSize = 14.sp, color = White)
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        LimeButton("Request on WhatsApp", onClick = {
            openWhatsApp(context, "Hello Smartinellis Innovation! I'd like to request a quote for: ${service.title}")
        })
        Spacer(Modifier.height(10.dp))
        OutlineButton("Call $PHONE_DISPLAY", onClick = { openDialer(context) })
        Spacer(Modifier.height(24.dp))
    }
}

// ---------------- PRICING ----------------
@Composable
fun PricingScreen() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        SectionTag("Transparent Pricing")
        Text("Plans That Scale With You", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(vertical = 6.dp))
        Text("Monthly bundles for ongoing support, or pay per task — whatever fits.", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(20.dp))

        plans.forEach { plan ->
            val borderCol = if (plan.featured) Lime else NavyBorder
            val borderW = if (plan.featured) 2.dp else 1.dp
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                border = BorderStroke(borderW, borderCol),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .background(Brush.linearGradient(listOf(NavyCard, NavyDeep)))
                        .padding(24.dp)
                ) {
                    if (plan.featured) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Lime)
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text("MOST POPULAR", color = Navy, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                        }
                        Spacer(Modifier.height(12.dp))
                    }
                    Text(plan.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(plan.price, fontSize = 34.sp, fontWeight = FontWeight.ExtraBold, color = if (plan.featured) Lime else White)
                        Spacer(Modifier.width(4.dp))
                        Text(plan.period, fontSize = 14.sp, color = Muted, modifier = Modifier.padding(bottom = 6.dp))
                    }
                    Text(plan.desc, color = Muted, fontSize = 13.sp)
                    Spacer(Modifier.height(14.dp))
                    plan.features.forEach { f ->
                        Row(modifier = Modifier.padding(vertical = 4.dp)) {
                            Text("✓  ", color = Lime, fontWeight = FontWeight.Bold)
                            Text(f, fontSize = 14.sp, color = Muted)
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    if (plan.featured) {
                        LimeButton("Choose ${plan.name}", onClick = {
                            openWhatsApp(context, "Hello! I'm interested in the ${plan.name} plan (${plan.price}/month).")
                        })
                    } else {
                        OutlineButton("Choose ${plan.name}", onClick = {
                            openWhatsApp(context, "Hello! I'm interested in the ${plan.name} plan (${plan.price}/month).")
                        })
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
        }

        Spacer(Modifier.height(6.dp))
        SectionTag("Flexible Options")
        Text("Prefer to pay per task?", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(vertical = 8.dp))
        SurfaceCard {
            services.forEachIndexed { idx, s ->
                Column(modifier = Modifier.padding(vertical = 10.dp)) {
                    Text(s.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(s.priceTag, color = Lime, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(s.retainer, color = Muted, fontSize = 12.sp)
                    }
                }
                if (idx < services.lastIndex) Divider(color = NavyBorder.copy(alpha = 0.5f), thickness = 1.dp)
            }
        }

        Spacer(Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Lime.copy(alpha = 0.12f))
                .padding(18.dp)
        ) {
            Text(
                "💡 Custom quotes for large projects. Get 10% off when you pay quarterly in advance.",
                color = Lime, fontSize = 13.sp, lineHeight = 20.sp
            )
        }
        Spacer(Modifier.height(24.dp))
    }
}

// ---------------- CONTACT ----------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen() {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var details by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf("Remote Technical Support") }
    var expanded by remember { mutableStateOf(false) }

    val options = services.map { it.title } + listOf("Monthly Plan (Starter / Business / Enterprise)", "Other / Not Sure Yet")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        SectionTag("Get In Touch")
        Text("Let's Talk Business", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(vertical = 6.dp))
        Text("Reach us directly or send a quote request via WhatsApp. We respond within one business day.", color = Muted, fontSize = 14.sp)

        Spacer(Modifier.height(18.dp))
        SurfaceCard(modifier = Modifier.fillMaxWidth().clickable { openDialer(context) }) {
            Text("📞  Call Us", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(PHONE_DISPLAY, color = Lime, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
        }
        Spacer(Modifier.height(10.dp))
        SurfaceCard(modifier = Modifier.fillMaxWidth().clickable {
            openWhatsApp(context, "Hello Smartinellis Innovation!")
        }) {
            Text("💬  WhatsApp", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Chat with us instantly — tap to open", color = Lime, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
        }
        Spacer(Modifier.height(10.dp))
        SurfaceCard(modifier = Modifier.fillMaxWidth().clickable { openEmail(context) }) {
            Text("✉️  Email Us", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(EMAIL, color = Lime, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
        }

        Spacer(Modifier.height(24.dp))
        Text("Request a Free Quote", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))

        val fieldColors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Lime,
            unfocusedBorderColor = NavyBorder,
            focusedLabelColor = Lime,
            unfocusedLabelColor = Muted,
            cursorColor = Lime,
            focusedTextColor = White,
            unfocusedTextColor = White,
                focusedContainerColor = NavyDeep,
                unfocusedContainerColor = NavyDeep
        )

        OutlinedTextField(
            value = name, onValueChange = { name = it },
            label = { Text("Your Name") },
            singleLine = true,
            colors = fieldColors,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = contact, onValueChange = { contact = it },
            label = { Text("Email or Phone") },
            singleLine = true,
            colors = fieldColors,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(10.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedService,
                onValueChange = {},
                readOnly = true,
                label = { Text("Service Needed") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth().menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option, color = White, fontSize = 13.sp) },
                        onClick = {
                            selectedService = option
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = details, onValueChange = { details = it },
            label = { Text("Briefly describe your task (optional)") },
            minLines = 3,
            colors = fieldColors,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(18.dp))

        LimeButton("Send via WhatsApp", onClick = {
            val msg = buildString {
                appendLine("Hello Smartinellis Innovation!")
                appendLine("New Quote Request")
                appendLine("Name: ${name.ifBlank { "-" }}")
                appendLine("Contact: ${contact.ifBlank { "-" }}")
                appendLine("Service: $selectedService")
                append("Details: ${details.ifBlank { "-" }}")
            }
            openWhatsApp(context, msg)
        })
        Spacer(Modifier.height(8.dp))
        Text(
            "Opens WhatsApp with your message pre-filled — nothing is stored.",
            color = Muted, fontSize = 11.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))
    }
}
