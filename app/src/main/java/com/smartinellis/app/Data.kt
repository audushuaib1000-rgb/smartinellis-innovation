package com.smartinellis.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.graphics.Color

val Navy = Color(0xFF0A1A33)
val NavyDeep = Color(0xFF0C2240)
val NavyCard = Color(0xFF102A4D)
val NavyBorder = Color(0xFF22416B)
val Lime = Color(0xFFA8E063)
val LimeDark = Color(0xFF7BD83F)
val Teal = Color(0xFF35C6B4)
val Muted = Color(0xFFA7B7CF)
val White = Color(0xFFFFFFFF)

const val PHONE_DISPLAY = "+234 807 550 1993"
const val PHONE_INTL = "2348075501993"
const val PHONE_TEL = "+2348075501993"
const val EMAIL = "solutions@smartinellis.com"

fun openWhatsApp(context: Context, message: String) {
    val url = "https://wa.me/$PHONE_INTL?text=${Uri.encode(message)}"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
}

fun openDialer(context: Context) {
    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$PHONE_TEL")))
}

fun openEmail(context: Context) {
    context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$EMAIL")))
}

data class ServiceInfo(
    val emoji: String,
    val title: String,
    val shortDesc: String,
    val priceTag: String,
    val fullDesc: String,
    val perTask: String,
    val perTaskNote: String,
    val retainer: String,
    val highlights: List<String>
)

val services = listOf(
    ServiceInfo(
        emoji = "🎧",
        title = "Remote Technical Support",
        shortDesc = "Fast troubleshooting and IT help for your tools, software, and tech issues.",
        priceTag = "₦5,000+ / session",
        fullDesc = "Get unstuck fast with remote troubleshooting, software setup, and day-to-day technical assistance delivered online.",
        perTask = "₦5,000 – ₦15,000",
        perTaskNote = "per session",
        retainer = "₦40,000 – ₦100,000/mo",
        highlights = listOf("Software installation & setup", "Troubleshooting & diagnostics", "Remote guidance via call/screen share", "Monthly support retainers available")
    ),
    ServiceInfo(
        emoji = "📊",
        title = "Microsoft Office Services",
        shortDesc = "Professional documents, spreadsheets, and presentations in Word, Excel & PowerPoint.",
        priceTag = "₦3,000+ / document",
        fullDesc = "Clean, well-formatted Word documents, Excel spreadsheets with formulas, and professional PowerPoint presentations.",
        perTask = "₦3,000 – ₦12,000",
        perTaskNote = "per document",
        retainer = "₦35,000 – ₦90,000/mo",
        highlights = listOf("Document formatting & typing", "Excel formulas, tables & charts", "Pitch decks & slide design", "Templates & mail merge")
    ),
    ServiceInfo(
        emoji = "💾",
        title = "Data Entry & Data Management",
        shortDesc = "Accurate, organised data entry and database cleanup you can rely on.",
        priceTag = "₦1,000 / 10 records",
        fullDesc = "Accurate data capture, cleaning, categorisation, and database maintenance — with careful attention to detail.",
        perTask = "₦1,000 / 10 records",
        perTaskNote = "₦10,000 minimum order",
        retainer = "₦50,000 – ₦120,000/mo",
        highlights = listOf("Fast, accurate data entry", "Spreadsheet & database cleanup", "Data categorisation & tagging", "Confidentiality guaranteed")
    ),
    ServiceInfo(
        emoji = "🔍",
        title = "Internet Research & Academic Support",
        shortDesc = "In-depth research, fact-checking, and academic assistance delivered on schedule.",
        priceTag = "₦10,000+ / project",
        fullDesc = "Thorough online research with credible sources, structured summaries, and well-organised findings.",
        perTask = "₦10,000 – ₦50,000",
        perTaskNote = "per project",
        retainer = "Custom quote",
        highlights = listOf("Market & competitor research", "Source-backed findings", "Structured reports & summaries", "Clear deadlines & communication")
    ),
    ServiceInfo(
        emoji = "📋",
        title = "Virtual Administrative Support",
        shortDesc = "Calendar, email, scheduling, and day-to-day admin handled professionally.",
        priceTag = "₦3,000+ / task",
        fullDesc = "Take routine office tasks off your plate — inbox management, scheduling, follow-ups, and document organisation.",
        perTask = "₦3,000 – ₦8,000",
        perTaskNote = "per task",
        retainer = "₦45,000 – ₦150,000/mo",
        highlights = listOf("Email & inbox management", "Calendar & appointment scheduling", "Travel & meeting coordination", "Daily, weekly, or monthly support")
    ),
    ServiceInfo(
        emoji = "📦",
        title = "Inventory & Record Management",
        shortDesc = "Structured inventory systems and clean, searchable records for your business.",
        priceTag = "₦60,000+ setup",
        fullDesc = "Set up and maintain reliable inventory and record-keeping systems so stock levels and business records stay organised.",
        perTask = "₦60,000+",
        perTaskNote = "one-time system setup",
        retainer = "₦50,000 – ₦120,000/mo",
        highlights = listOf("Custom inventory spreadsheets", "Stock tracking & reorder alerts", "SKU & record organisation", "Ongoing stock audits")
    ),
    ServiceInfo(
        emoji = "📝",
        title = "Online Registrations & Forms",
        shortDesc = "Smooth, error-free online registrations and form processing on your behalf.",
        priceTag = "₦3,000+ / registration",
        fullDesc = "We handle time-consuming online registrations, application portals, and form submissions accurately.",
        perTask = "₦3,000 – ₦10,000",
        perTaskNote = "per registration",
        retainer = "₦20,000 – ₦60,000/mo",
        highlights = listOf("Business & portal registrations", "Bulk form filling & submission", "Document upload & verification", "Submission confirmations kept")
    ),
    ServiceInfo(
        emoji = "👥",
        title = "Customer Data & Documentation",
        shortDesc = "Well-organised customer records and documentation that scale with your business.",
        priceTag = "₦60,000+ / month",
        fullDesc = "Keep customer records, files, and business documentation tidy, accessible, and properly structured.",
        perTask = "Custom quote",
        perTaskNote = "based on volume",
        retainer = "₦60,000 – ₦200,000/mo",
        highlights = listOf("CRM & customer list cleanup", "Cloud folder & file structuring", "Standardised documentation", "Regular maintenance & backups")
    )
)

data class Plan(
    val name: String,
    val price: String,
    val period: String,
    val desc: String,
    val features: List<String>,
    val featured: Boolean = false
)

val plans = listOf(
    Plan(
        name = "Starter",
        price = "₦50,000",
        period = "/month",
        desc = "Perfect for small tasks and light support needs.",
        features = listOf("Up to 10 hours / month", "Data entry & admin tasks", "Microsoft Office services", "Email support")
    ),
    Plan(
        name = "Business",
        price = "₦120,000",
        period = "/month",
        desc = "Full support for growing teams and busy operations.",
        features = listOf("Up to 25 hours / month", "All 8 services included", "Research & registrations", "Priority response (12 hrs)", "Monthly progress report"),
        featured = true
    ),
    Plan(
        name = "Enterprise",
        price = "₦250,000+",
        period = "/month",
        desc = "Dedicated support for high-volume operations.",
        features = listOf("Dedicated virtual assistant", "Inventory & documentation mgmt", "Priority response (6 hrs)", "Custom workflows & reporting")
    )
)
