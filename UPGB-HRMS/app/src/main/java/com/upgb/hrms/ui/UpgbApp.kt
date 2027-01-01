package com.upgb.hrms.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalContext
import com.upgb.hrms.R

private val BankBlue = Color(0xFF0866A8)
private val LeafGreen = Color(0xFF4AAE4B)
private val Pale = Color(0xFFF3F7FA)

@Composable fun UpgbApp() {
    var loggedIn by remember { mutableStateOf(false) }
    var page by remember { mutableStateOf("Dashboard") }
    MaterialTheme(colorScheme = lightColorScheme(primary = BankBlue, secondary = LeafGreen, background = Pale)) {
        if (!loggedIn) LoginScreen { loggedIn = true }
        else when (page) {
            "Salary Slip" -> SalaryScreen { page = "Dashboard" }
            else -> DashboardScreen(onOpen = { page = it })
        }
    }
}

@Composable private fun BrandHeader(compact: Boolean = false) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Image(painterResource(R.drawable.upgb_logo), null, Modifier.height(if (compact) 90.dp else 142.dp).width(if (compact) 190.dp else 250.dp))
        Text("UPGB HRMS", color = BankBlue, fontSize = if (compact) 21.sp else 25.sp, fontWeight = FontWeight.Bold)
        Text("Employee Self Service", color = LeafGreen, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable private fun LoginScreen(onLogin: () -> Unit) {
    var employeeId by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(Pale).verticalScroll(rememberScrollState()).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        BrandHeader()
        Spacer(Modifier.height(26.dp))
        Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(3.dp)) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Employee Login", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = BankBlue)
                OutlinedTextField(employeeId, { employeeId = it }, label = { Text("Employee ID") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(password, { password = it }, label = { Text("Password") }, singleLine = true, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                if (loginError) Text("Invalid Employee ID or Password", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                Button(onClick = {
                    loginError = !(employeeId.trim() == "112933" && password == "Garh@5725")
                    if (!loginError) onLogin()
                }, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(12.dp)) { Text("LOGIN") }
                Text("Demo-only login. Not connected to the bank's authentication system.", fontSize = 11.sp, color = Color.Gray)
            }
        }
    }
}

private val modules = listOf(
    Triple("Personal Details", Icons.Default.Person, "Personal information"),
    Triple("Family Details", Icons.Default.People, "Family and dependents"),
    Triple("Salary Account", Icons.Default.AccountBalance, "Bank account information"),
    Triple("Salary Slip", Icons.Default.ReceiptLong, "Monthly PDF download and preview"),
    Triple("Salary & Tax", Icons.Default.CurrencyRupee, "Earnings, deductions and tax"),
    Triple("NPS Details", Icons.Default.Savings, "NPS information"),
    Triple("Nominee Details", Icons.Default.AssignmentInd, "Nominee information"),
    Triple("Service Details", Icons.Default.Work, "Posting and service history"),
    Triple("Leave Details", Icons.Default.EventAvailable, "Leave information"),
    Triple("HRMS Requests", Icons.Default.Assignment, "Submit and track requests"),
    Triple("Documents", Icons.Default.Folder, "Employee documents"),
    Triple("Notifications", Icons.Default.Notifications, "HR updates")
)

@Composable private fun DashboardScreen(onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize().background(Pale).verticalScroll(rememberScrollState()).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(R.drawable.upgb_leaf), null, Modifier.size(48.dp))
            Spacer(Modifier.width(10.dp)); Column { Text("UPGB HRMS", color = BankBlue, fontWeight = FontWeight.Bold, fontSize = 22.sp); Text("Employee Dashboard", color = Color.Gray, fontSize = 12.sp) }
            Spacer(Modifier.weight(1f)); Icon(Icons.Default.NotificationsNone, null, tint = BankBlue)
        }
        Spacer(Modifier.height(18.dp))
        Card(colors = CardDefaults.cardColors(containerColor = BankBlue), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) { Text("Welcome", color = Color.White.copy(alpha = .8f)); Text("Employee", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text("Your employee self-service portal", color = Color.White.copy(alpha = .9f), fontSize = 12.sp) }
        }
        Spacer(Modifier.height(20.dp)); Text("Employee Services", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = BankBlue); Spacer(Modifier.height(10.dp))
        modules.chunked(2).forEach { pair -> Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            pair.forEach { (name, icon, desc) -> Card(onClick = { onOpen(name) }, modifier = Modifier.weight(1f).padding(bottom = 10.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(14.dp).height(104.dp), verticalArrangement = Arrangement.SpaceBetween) { Icon(icon, null, tint = LeafGreen, modifier = Modifier.size(27.dp)); Text(name, color = BankBlue, fontWeight = FontWeight.Bold, fontSize = 13.sp); Text(desc, color = Color.Gray, fontSize = 10.sp, lineHeight = 12.sp) }
            } }
            if (pair.size == 1) Spacer(Modifier.weight(1f))
        } }
        Text("Attendance module is not included.", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(vertical = 10.dp))
    }
}

@Composable private fun SalaryScreen(onBack: () -> Unit) {
    var month by remember { mutableStateOf("November") }; var year by remember { mutableStateOf("2026") }
    var preview by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(Pale).verticalScroll(rememberScrollState()).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = BankBlue) }; Text("Salary Slip", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = BankBlue) }
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Select Month & Year", fontWeight = FontWeight.SemiBold, color = BankBlue)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    var mExpanded by remember { mutableStateOf(false) }; var yExpanded by remember { mutableStateOf(false) }
                    Box(Modifier.weight(1f)) { OutlinedButton(onClick = { mExpanded = true }, modifier = Modifier.fillMaxWidth()) { Text(month, maxLines = 1) }; DropdownMenu(mExpanded, { mExpanded = false }) { listOf("January","February","March","April","May","June","July","August","September","October","November","December").forEach { DropdownMenuItem(text = { Text(it) }, onClick = { month = it; mExpanded = false }) } } }
                    Box(Modifier.weight(.7f)) { OutlinedButton(onClick = { yExpanded = true }, modifier = Modifier.fillMaxWidth()) { Text(year) }; DropdownMenu(yExpanded, { yExpanded = false }) { (2024..2027).forEach { DropdownMenuItem(text = { Text(it.toString()) }, onClick = { year = it.toString(); yExpanded = false }) } } }
                    Button(onClick = { }, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 12.dp)) { Icon(Icons.Default.Download, null, Modifier.size(17.dp)); Spacer(Modifier.width(4.dp)); Text("Download", fontSize = 11.sp) }
                }
            }
        }
        Spacer(Modifier.height(16.dp)); Text("Salary Slip Preview", fontWeight = FontWeight.Bold, color = BankBlue, fontSize = 18.sp); Spacer(Modifier.height(8.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Default.PictureAsPdf, null, tint = BankBlue, modifier = Modifier.size(52.dp)); Text("$month $year", fontWeight = FontWeight.Bold, color = BankBlue, fontSize = 18.sp)
                Text("Your original payslip PDF will appear here after secure HRMS integration.", color = Color.Gray, fontSize = 12.sp)
                OutlinedButton(onClick = { preview = !preview }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Visibility, null); Spacer(Modifier.width(8.dp)); Text(if (preview) "Hide Preview" else "Preview Salary Slip") }
                if (preview) Text("PDF preview is pending connection to the bank-authorized payslip service.", color = LeafGreen, fontSize = 12.sp)
            }
        }
    }
}
