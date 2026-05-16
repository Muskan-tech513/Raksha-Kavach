package com.mindmatrix.rakshakavach

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private val Yellow = Color(0xFFFFD60A)
private val Black = Color(0xFF1A1A1A)
private val Sandal = Color(0xFFC19A6B)
private val Red = Color(0xFFE63946)
private val Green = Color(0xFF2A9D8F)
private val Cream = Color(0xFFFAF3E0)
private val Paper = Color(0xFFFFFCF3)
private val Steel = Color(0xFF343A40)

enum class Role { Worker, Supervisor }
enum class Screen { Splash, Role, Phone, Otp, WorkerHome, Tasks, Checklist, Risk, Avatar, Quiz, Incident, Profile, Training, Emergency, Supervisor, WorkerDetail, Reports, Alerts, TeamAnalytics }

data class SafetyTask(val name: String, val risk: String, val injury: String, val gear: List<String>, val icon: ImageVector)
data class Worker(val name: String, val task: String, val score: Int, val compliance: Int, val incidents: Int)

private val tasks = listOf(
    SafetyTask("Welding", "HIGH", "Burns and eye damage", listOf("Helmet", "Welding Goggles", "Gloves", "Fire Apron"), Icons.Default.Construction),
    SafetyTask("Digging Trench", "MEDIUM", "Foot injury and collapse risk", listOf("Helmet", "Boots", "Gloves"), Icons.Default.Engineering),
    SafetyTask("Height Work", "HIGH", "Fall injury", listOf("Helmet", "Harness", "Boots"), Icons.Default.Security),
    SafetyTask("Demolition", "HIGH", "Dust, impact and cuts", listOf("Helmet", "Goggles", "Mask", "Boots"), Icons.Default.Warning),
    SafetyTask("Masonry", "LOW", "Hand injury and dust exposure", listOf("Helmet", "Gloves"), Icons.Default.Handyman),
    SafetyTask("Electrical", "HIGH", "Electric shock", listOf("Insulated Gloves", "Boots", "Goggles"), Icons.Default.Bolt)
)

private val workers = listOf(
    Worker("Ramesh Kumar", "Welding", 85, 100, 0),
    Worker("Asha Devi", "Height Work", 78, 67, 1),
    Worker("Imran Khan", "Electrical", 91, 100, 0),
    Worker("Sita Rao", "Masonry", 72, 50, 2)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RakshaKavachApp() }
    }
}

@Composable
fun RakshaKavachApp() {
    var screen by remember { mutableStateOf(Screen.Splash) }
    var role by remember { mutableStateOf(Role.Worker) }
    var phone by remember { mutableStateOf("") }
    var task by remember { mutableStateOf(tasks.first()) }
    var worker by remember { mutableStateOf(workers.first()) }
    val checked = remember { mutableStateMapOf<String, Boolean>() }

    MaterialTheme {
        when (screen) {
            Screen.Splash -> Splash { screen = Screen.Role }
            Screen.Role -> RoleSelect { role = it; screen = Screen.Phone }
            Screen.Phone -> Phone(role, phone, { phone = it }, { screen = Screen.Role }) { screen = Screen.Otp }
            Screen.Otp -> Otp(phone, role, { screen = Screen.Phone }) { screen = if (role == Role.Worker) Screen.WorkerHome else Screen.Supervisor }
            Screen.WorkerHome -> WorkerHome(
                { screen = Screen.Tasks }, { screen = Screen.Risk }, { screen = Screen.Avatar },
                { screen = Screen.Quiz }, { screen = Screen.Incident }, { screen = Screen.Profile },
                { screen = Screen.Training }, { screen = Screen.Emergency }
            )
            Screen.Tasks -> Tasks({ screen = Screen.WorkerHome }) {
                task = it
                checked.clear()
                it.gear.forEach { gear -> checked[gear] = false }
                screen = Screen.Checklist
            }
            Screen.Checklist -> Checklist(task, checked, { screen = Screen.Tasks }, { screen = Screen.Risk }) { screen = Screen.Avatar }
            Screen.Risk -> Risk(task, checked, { screen = Screen.WorkerHome }) { screen = Screen.Checklist }
            Screen.Avatar -> Avatar(task, checked) { screen = Screen.WorkerHome }
            Screen.Quiz -> Quiz { screen = Screen.WorkerHome }
            Screen.Incident -> Incident { screen = Screen.WorkerHome }
            Screen.Profile -> Profile { screen = Screen.WorkerHome }
            Screen.Training -> Training { screen = Screen.WorkerHome }
            Screen.Emergency -> Emergency { screen = Screen.WorkerHome }
            Screen.Supervisor -> Supervisor(
                { worker = it; screen = Screen.WorkerDetail },
                { screen = Screen.Reports },
                { screen = Screen.Alerts },
                { screen = Screen.TeamAnalytics }
            )
            Screen.WorkerDetail -> WorkerDetail(worker) { screen = Screen.Supervisor }
            Screen.Reports -> Reports { screen = Screen.Supervisor }
            Screen.Alerts -> Alerts { screen = Screen.Supervisor }
            Screen.TeamAnalytics -> TeamAnalytics { screen = Screen.Supervisor }
        }
    }
}

@Composable
private fun Splash(done: () -> Unit) {
    LaunchedEffect(Unit) { delay(1400); done() }
    Box(Modifier.fillMaxSize().background(Black), Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Icon(Icons.Default.Shield, null, Modifier.size(116.dp), Yellow)
            Text("RAKSHA-KAVACH", color = Yellow, fontSize = 32.sp, fontWeight = FontWeight.Black)
            Text("Your Shield at Work", color = Color.White)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf(Green, Yellow, Red).forEach { Box(Modifier.size(12.dp).clip(CircleShape).background(it)) } }
        }
    }
}

@Composable
private fun RoleSelect(next: (Role) -> Unit) = Page("Who are you?", "Choose your daily safety mode.") {
    LanguageBanner()
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        RoleCard("Worker", "Track my safety daily", Icons.Default.Engineering, Yellow, Black, Modifier.weight(1f)) { next(Role.Worker) }
        RoleCard("Supervisor", "Monitor my team", Icons.Default.Groups, Black, Yellow, Modifier.weight(1f)) { next(Role.Supervisor) }
    }
    RequirementStrip("Offline demo today. Ready for Firebase OTP, Room DB, FCM and backend sync.")
    Text("Powered by MindMatrix", Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.DarkGray)
}

@Composable
private fun Phone(role: Role, phone: String, change: (String) -> Unit, back: () -> Unit, send: () -> Unit) = Page("Enter Phone Number", "Role selected: ${role.name}", back) {
    Icon(Icons.Default.PhoneAndroid, null, Modifier.size(78.dp), Black)
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.height(58.dp).border(2.dp, Black, RoundedCornerShape(8.dp)).padding(horizontal = 16.dp), Alignment.Center) { Text("+91", fontWeight = FontWeight.Bold, fontSize = 20.sp) }
        OutlinedTextField(phone, { change(it.filter(Char::isDigit).take(10)) }, Modifier.weight(1f), label = { Text("Phone number") }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
    }
    Text("Demo OTP: 123456", color = Color.DarkGray)
    Primary("SEND OTP", phone.length == 10, send)
}

@Composable
private fun Otp(phone: String, role: Role, back: () -> Unit, verify: () -> Unit) = Page("Verify OTP", "Sent to +91-$phone", back) {
    var otp by remember { mutableStateOf("") }
    Icon(Icons.Default.Lock, null, Modifier.size(78.dp), Yellow)
    OutlinedTextField(otp, { otp = it.filter(Char::isDigit).take(6) }, Modifier.fillMaxWidth(), label = { Text("6-digit OTP") }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
    Text("This prototype verifies locally and opens the ${role.name.lowercase()} dashboard.", color = Color.DarkGray)
    Primary("VERIFY", otp.length == 6, verify)
}

@Composable
private fun WorkerHome(tasksNav: () -> Unit, risk: () -> Unit, avatar: () -> Unit, quiz: () -> Unit, incident: () -> Unit, profile: () -> Unit, training: () -> Unit, emergency: () -> Unit) = Page("Hi, Ramesh", "5-day safe streak") {
    ReadinessCard()
    ScoreCard(85, "Your Safety Score", "Keep it up. Full PPE today adds +5.")
    EmergencyStrip(emergency)
    TodayShiftCard()
    Title("Today's Task")
    Primary("CHOOSE TASK", true, tasksNav)
    Title("Quick Actions")
    Grid(listOf("Checklist" to Icons.Default.FactCheck, "Risk Meter" to Icons.Default.Analytics, "Daily Quiz" to Icons.Default.Quiz, "Report Incident" to Icons.Default.Report), listOf(tasksNav, risk, quiz, incident))
    Grid(listOf("Training" to Icons.Default.School, "Emergency" to Icons.Default.MedicalServices), listOf(training, emergency))
    CardBlock(Modifier.clickable(onClick = avatar)) { Row(verticalAlignment = Alignment.CenterVertically) { WorkerAvatar(tasks.first(), tasks.first().gear.associateWith { true }, true); Spacer(Modifier.width(14.dp)); Column { Text("Avatar Preview", fontWeight = FontWeight.Black); Text("Tap to view full compliance") } } }
    Grid(listOf("Tasks" to Icons.Default.Assignment, "Avatar" to Icons.Default.Person, "Profile" to Icons.Default.AccountCircle, "Alerts" to Icons.Default.Notifications), listOf(tasksNav, avatar, profile, {}))
}

@Composable
private fun Tasks(back: () -> Unit, pick: (SafetyTask) -> Unit) = Page("Select Your Task Today", "Gear rules change with the job.", back) {
    var query by remember { mutableStateOf("") }
    var riskFilter by remember { mutableStateOf("ALL") }
    OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(), label = { Text("Search task or gear") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true)
    FilterRow(listOf("ALL", "HIGH", "MEDIUM", "LOW"), riskFilter) { riskFilter = it }
    val filtered = tasks.filter {
        (riskFilter == "ALL" || it.risk == riskFilter) &&
            (it.name.contains(query, true) || it.gear.any { gear -> gear.contains(query, true) })
    }
    if (filtered.isEmpty()) WarningStrip("No task found. Try helmet, boots, welding or electrical.")
    filtered.forEach { TaskRow(it) { pick(it) } }
}

@Composable
private fun Checklist(task: SafetyTask, checked: MutableMap<String, Boolean>, back: () -> Unit, risk: () -> Unit, done: () -> Unit) = Page("Safety Check: ${task.name}", "${checked.values.count { it }} / ${task.gear.size} items checked", back) {
    var toolboxTalk by remember { mutableStateOf(false) }
    var buddyVerified by remember { mutableStateOf(false) }
    task.gear.forEach { gear -> GearRow(gear, checked[gear] == true) { checked[gear] = !(checked[gear] ?: false) } }
    GearRow("Toolbox talk completed", toolboxTalk) { toolboxTalk = !toolboxTalk }
    GearRow("Buddy verified my PPE", buddyVerified) { buddyVerified = !buddyVerified }
    MeterLine(compliance(task, checked))
    SafetyAdvice(task, checked)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedButton(risk, Modifier.weight(1f)) { Text("RISK METER") }
        Button(done, Modifier.weight(1f), colors = ButtonDefaults.buttonColors(if (checked.values.count { it } == task.gear.size && toolboxTalk && buddyVerified) Yellow else Red, Black)) { Text(if (checked.values.count { it } == task.gear.size && toolboxTalk && buddyVerified) "CONFIRM" else "PROCEED?") }
    }
    if (checked.values.count { it } != task.gear.size || !toolboxTalk || !buddyVerified) WarningStrip("HIGH RISK - missing PPE or verification will lower the safety score.")
}

@Composable
private fun Risk(task: SafetyTask, checked: Map<String, Boolean>, back: () -> Unit, fix: () -> Unit) {
    val risk = 100 - compliance(task, checked)
    Box(Modifier.fillMaxSize().background(Black)) {
        Column(Modifier.fillMaxSize().padding(18.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Header("RISK METER", "Likely injury: ${task.injury}", back, true)
            RiskGauge(risk)
            Text(if (risk <= 30) "SAFE" else if (risk <= 70) "CAUTION" else "DANGER", color = riskColor(risk), fontSize = 36.sp, fontWeight = FontWeight.Black)
            Text("$risk% risk for ${task.name}", color = Color.White)
            task.gear.filter { checked[it] != true }.forEach { WarningStrip("Missing: $it") }
            Primary("FIX MY GEAR", true, fix)
        }
    }
}

@Composable
private fun Avatar(task: SafetyTask, checked: Map<String, Boolean>, back: () -> Unit) = Page("Your Safety Avatar", "${compliance(task, checked)}% compliant for ${task.name}", back) {
    ComplianceSummary(task, checked)
    WorkerAvatar(task, checked)
    task.gear.forEach { Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) { Text(it, fontWeight = FontWeight.Bold); Icon(if (checked[it] == true) Icons.Default.Check else Icons.Default.Warning, null, tint = if (checked[it] == true) Green else Red) } }
    Primary("DONE", true, back)
}

@Composable
private fun Quiz(back: () -> Unit) = Page("Daily Safety Quiz", "Earn safety points.", back) {
    val q = listOf("What is mandatory for welding?" to listOf("Goggles", "Sandals", "Loose scarf", "No helmet"), "Before height work, wear:" to listOf("Harness", "Slippers", "Loose belt", "Nothing"), "A near-miss report captures:" to listOf("An avoided accident", "Lunch", "Salary", "Attendance"))
    var index by remember { mutableIntStateOf(0) }; var score by remember { mutableIntStateOf(0) }; var done by remember { mutableStateOf(false) }
    if (done) { ScoreCard((score * 100) / q.size, "You scored $score/${q.size}", "+${score * 5} safety points earned"); Primary("CONTINUE", true, back) }
    else { CardBlock { Text(q[index].first, fontSize = 20.sp, fontWeight = FontWeight.Black) }; q[index].second.forEachIndexed { i, option -> OutlinedButton({ if (i == 0) score++; if (index == q.lastIndex) done = true else index++ }, Modifier.fillMaxWidth()) { Text(option, Modifier.fillMaxWidth(), textAlign = TextAlign.Start) } } }
}

@Composable
private fun Incident(back: () -> Unit) = Page("Report Incident", "Near-miss logs prevent real injuries.", back) {
    var description by remember { mutableStateOf("") }; var sent by remember { mutableStateOf(false) }; var severity by remember { mutableStateOf(1f) }
    if (sent) { Icon(Icons.Default.CheckCircle, null, Modifier.size(90.dp), Green); Text("Report RK-2026-0012 submitted to Supervisor.", fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center); Primary("BACK HOME", true, back) }
    else { Chips(listOf("Near-Miss", "Minor Injury", "Equipment Failure", "Unsafe Condition")); OutlinedTextField("Site A, Bengaluru", { _ -> }, Modifier.fillMaxWidth(), label = { Text("Location") }); OutlinedTextField(description, { description = it }, Modifier.fillMaxWidth(), label = { Text("Description") }, minLines = 4); Text("Severity: ${listOf("Low", "Medium", "High")[severity.roundToInt()]}", fontWeight = FontWeight.Bold); Slider(severity, { severity = it }, valueRange = 0f..2f, steps = 1); Primary("SUBMIT REPORT", description.isNotBlank()) { sent = true } }
}

@Composable
private fun Profile(back: () -> Unit) = Page("Profile", "Ramesh Kumar - Worker", back) { ScoreCard(85, "Safety Score", "7 days safe streak"); Title("Badges Earned"); Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { Badge("Helmet Hero"); Badge("Quiz Master") }; Title("Statistics"); Stat("Total tasks completed", "18"); Stat("Quizzes attempted", "9"); Stat("Incidents reported", "1"); Stat("Average compliance", "82%"); Title("History"); HistoryRow("Today", "Welding", "100% PPE", Green); HistoryRow("Yesterday", "Electrical", "67% PPE", Yellow); HistoryRow("Mon", "Height Work", "Missing harness", Red) }

@Composable
private fun Training(back: () -> Unit) = Page("Safety Training", "Short modules for today's job.", back) {
    TrainingModule("Welding Eye Safety", "4 min", 0.75f, Icons.Default.Visibility)
    TrainingModule("Working at Height", "6 min", 0.35f, Icons.Default.Security)
    TrainingModule("Electrical Lockout", "5 min", 0.55f, Icons.Default.Bolt)
    TrainingModule("Incident Reporting", "3 min", 1f, Icons.Default.Report)
    CardBlock { Text("Smart recommendation", fontWeight = FontWeight.Black); Text("Because your selected task is Welding, complete Eye Safety before starting the shift.") }
}

@Composable
private fun Emergency(back: () -> Unit) = Page("Emergency Mode", "Fast actions for site incidents.", back) {
    CardBlock { Text("SOS READY", color = Red, fontWeight = FontWeight.Black, fontSize = 28.sp); Text("Long-press behavior can be wired to phone, SMS and FCM when Firebase is added.") }
    Primary("SEND SOS TO SUPERVISOR", true, back)
    Title("Emergency Contacts")
    Stat("Site Supervisor", "+91 90000 11111")
    Stat("Ambulance", "108")
    Stat("Fire", "101")
    Title("First Aid Quick Guide")
    FirstAid("Burns", "Cool under clean running water for 20 minutes. Do not apply oil.")
    FirstAid("Electric shock", "Switch off power first. Do not touch the person until safe.")
    FirstAid("Fall injury", "Do not move the worker unless there is immediate danger.")
}

@Composable
private fun Supervisor(worker: (Worker) -> Unit, reports: () -> Unit, alerts: () -> Unit, analytics: () -> Unit) = Page("Supervisor Dashboard", "Team safety overview") {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Mini("Workers", "24", Modifier.weight(1f)); Mini("Active", "18", Modifier.weight(1f)); Mini("Avg", "82", Modifier.weight(1f)); Mini("Open", "3", Modifier.weight(1f), Red) }
    SupervisorInsight()
    Title("Worker List"); workers.forEach { WorkerRow(it) { worker(it) } }
    Title("Quick Actions"); Grid(listOf("Reports" to Icons.Default.Analytics, "Alerts" to Icons.Default.Notifications, "Analytics" to Icons.Default.QueryStats, "Incidents" to Icons.Default.Report), listOf(reports, alerts, analytics, {}))
}

@Composable
private fun WorkerDetail(w: Worker, back: () -> Unit) = Page(w.name, "Phone: +91 98765 43210", back) { ScoreCard(w.score, "Safety Score", "${w.compliance}% PPE compliance today"); Stat("Today's task", w.task); Stat("Quiz performance", "4 / 5 average"); Stat("Incident history", "${w.incidents} open"); Primary("SEND ALERT", true, back) }

@Composable
private fun Reports(back: () -> Unit) = Page("Safety Reports", "Weekly compliance and incident analytics", back) { Chips(listOf("Week", "Worker", "Task")); CardBlock { Text("Weekly Safety Compliance", fontWeight = FontWeight.Black, fontSize = 20.sp); listOf("Mon" to .82f, "Tue" to .76f, "Wed" to .91f, "Thu" to .68f, "Fri" to .87f).forEach { Bar(it.first, it.second) } }; Primary("EXPORT PDF", true, back) }

@Composable
private fun Alerts(back: () -> Unit) = Page("Notifications", "Safety reminders and supervisor alerts", back) { listOf("Start-of-day PPE reminder", "Quiz available", "Height work alert sent", "Incident RK-2026-0012 updated").forEach { CardBlock { Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.Notifications, null, tint = Yellow); Spacer(Modifier.width(12.dp)); Text(it, fontWeight = FontWeight.Bold) } } } }

@Composable
private fun TeamAnalytics(back: () -> Unit) = Page("Team Analytics", "Risk heatmap and coaching priorities", back) {
    CardBlock { Text("Compliance by task", fontWeight = FontWeight.Black, fontSize = 20.sp); Bar("Weld", .78f); Bar("Height", .62f); Bar("Elec", .88f); Bar("Demo", .54f); Bar("Mason", .92f) }
    CardBlock { Text("Risk heatmap", fontWeight = FontWeight.Black, fontSize = 20.sp); HeatCell("High risk + low compliance", "4 workers", Red); HeatCell("High risk + improving", "7 workers", Yellow); HeatCell("Low risk + compliant", "13 workers", Green) }
    Title("Recommended actions")
    ActionPlan("Send harness reminder", "Asha Devi and 3 height-work workers missed buddy verification.")
    ActionPlan("Schedule eye-safety toolbox talk", "Welding compliance fell 9% compared with yesterday.")
    ActionPlan("Close incident reports", "3 reports need supervisor resolution before shift end.")
}

@Composable
private fun Page(title: String, sub: String, back: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) = Box(Modifier.fillMaxSize().background(Cream)) {
    Canvas(Modifier.fillMaxSize()) {
        val gap = 42.dp.toPx()
        for (x in 0..(size.width / gap).toInt()) {
            for (y in 0..(size.height / gap).toInt()) {
                drawCircle(Sandal.copy(.07f), 2.2.dp.toPx(), Offset(x * gap, y * gap))
            }
        }
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Header(title, sub, back)
        content()
    }
}

@Composable
private fun Header(title: String, sub: String, back: (() -> Unit)?, dark: Boolean = false) = Row(
    Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Brush.horizontalGradient(if (dark) listOf(Black, Black) else listOf(Yellow, Color(0xFFFFE66D))))
        .padding(12.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    if (back != null) IconButton(back) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = if (dark) Color.White else Black) }
    Icon(Icons.Default.Shield, null, tint = if (dark) Yellow else Black, modifier = Modifier.size(34.dp))
    Spacer(Modifier.width(10.dp))
    Column(Modifier.weight(1f)) {
        Text(title, color = if (dark) Yellow else Black, fontWeight = FontWeight.Black, fontSize = 24.sp)
        Text(sub, color = if (dark) Color.White else Steel, fontSize = 13.sp)
    }
    Text("EN | HI", color = if (dark) Yellow else Black, fontWeight = FontWeight.Black, fontSize = 12.sp)
}

@Composable
private fun Primary(text: String, enabled: Boolean = true, click: () -> Unit) = Button(click, Modifier.fillMaxWidth().height(54.dp), enabled = enabled, colors = ButtonDefaults.buttonColors(Yellow, Black, disabledContainerColor = Color.LightGray)) { Text(text, fontWeight = FontWeight.Black) }

@Composable
private fun RoleCard(title: String, sub: String, icon: ImageVector, bg: Color, fg: Color, mod: Modifier, click: () -> Unit) = Card(mod.height(184.dp).clickable(onClick = click), colors = CardDefaults.cardColors(bg), shape = RoundedCornerShape(8.dp)) { Column(Modifier.fillMaxSize().padding(14.dp), Arrangement.Center, Alignment.CenterHorizontally) { Icon(icon, null, Modifier.size(58.dp), fg); Text(title, color = fg, fontSize = 21.sp, fontWeight = FontWeight.Black); Text(sub, color = fg.copy(.8f), textAlign = TextAlign.Center) } }

@Composable
private fun ScoreCard(score: Int, title: String, sub: String) = Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(Color.Transparent), shape = RoundedCornerShape(8.dp)) { Row(Modifier.background(Brush.horizontalGradient(listOf(Yellow, Sandal))).padding(18.dp), verticalAlignment = Alignment.CenterVertically) { ScoreRing(score); Spacer(Modifier.width(16.dp)); Column { Text("$score / 100", fontSize = 30.sp, fontWeight = FontWeight.Black); Text(title, fontWeight = FontWeight.Bold); Text(sub) } } }

@Composable
private fun ScoreRing(score: Int) = Canvas(Modifier.size(82.dp)) { drawArc(Color.White.copy(.55f), -90f, 360f, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round)); drawArc(Black, -90f, 360f * score / 100f, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round)) }

@Composable
private fun Title(t: String) = Text(t, fontWeight = FontWeight.Black, fontSize = 19.sp, modifier = Modifier.padding(top = 4.dp))

@Composable
private fun CardBlock(mod: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) = Card(
    mod.fillMaxWidth().border(1.dp, Black.copy(.08f), RoundedCornerShape(8.dp)),
    colors = CardDefaults.cardColors(Paper),
    shape = RoundedCornerShape(8.dp),
    elevation = CardDefaults.cardElevation(2.dp)
) { Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = content) }

@Composable
private fun Grid(items: List<Pair<String, ImageVector>>, clicks: List<() -> Unit>) = Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { items.chunked(2).forEachIndexed { r, row -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { row.forEachIndexed { c, item -> CardBlock(Modifier.weight(1f).height(100.dp).clickable(onClick = clicks[r * 2 + c])) { Icon(item.second, null, tint = Black); Text(item.first, fontWeight = FontWeight.Bold) } } } } }

@Composable
private fun TaskRow(t: SafetyTask, click: () -> Unit) = CardBlock(Modifier.clickable(onClick = click)) { Row(verticalAlignment = Alignment.CenterVertically) { Icon(t.icon, null, Modifier.size(52.dp), riskColor(if (t.risk == "HIGH") 90 else if (t.risk == "MEDIUM") 55 else 20)); Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text(t.name, fontWeight = FontWeight.Black, fontSize = 19.sp); Text(t.gear.joinToString(" | "), fontSize = 12.sp) }; RiskBadge(t.risk) } }

@Composable
private fun GearRow(gear: String, checked: Boolean, toggle: () -> Unit) = CardBlock(Modifier.clickable(onClick = toggle)) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.HealthAndSafety, null, tint = if (checked) Green else Black); Spacer(Modifier.width(12.dp)); Text(gear, Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 18.sp); Checkbox(checked, { toggle() }) } }

@Composable
private fun RiskBadge(risk: String) { val c = when (risk) { "HIGH" -> Red; "MEDIUM" -> Yellow; else -> Green }; Text(risk, color = if (risk == "MEDIUM") Black else Color.White, fontWeight = FontWeight.Black, modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(c).padding(horizontal = 9.dp, vertical = 5.dp)) }

@Composable
private fun MeterLine(compliance: Int) = CardBlock { Text("Live risk meter", fontWeight = FontWeight.Black); Box(Modifier.fillMaxWidth().height(16.dp).clip(RoundedCornerShape(8.dp)).background(Red.copy(.25f))) { Box(Modifier.fillMaxWidth(compliance / 100f).height(16.dp).background(Green)) }; Text("$compliance% compliant") }

@Composable
private fun WarningStrip(text: String) = Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Red.copy(.14f)).border(1.dp, Red, RoundedCornerShape(8.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.Warning, null, tint = Red); Spacer(Modifier.width(8.dp)); Text(text, color = Red, fontWeight = FontWeight.Bold) }

@Composable
private fun RiskGauge(risk: Int) = Canvas(Modifier.size(250.dp, 150.dp)) { val stroke = Stroke(22.dp.toPx(), cap = StrokeCap.Round); val top = Offset(18.dp.toPx(), 18.dp.toPx()); val arc = Size(size.width - 36.dp.toPx(), size.width - 36.dp.toPx()); drawArc(Green, 180f, 54f, false, top, arc, style = stroke); drawArc(Yellow, 234f, 72f, false, top, arc, style = stroke); drawArc(Red, 306f, 54f, false, top, arc, style = stroke); val a = PI + PI * risk.coerceIn(0, 100) / 100f; val center = Offset(arc.width / 2 + 18.dp.toPx(), arc.width / 2 + 18.dp.toPx()); val end = Offset(center.x + cos(a).toFloat() * 85.dp.toPx(), center.y + sin(a).toFloat() * 85.dp.toPx()); drawLine(Color.White, center, end, 6.dp.toPx(), StrokeCap.Round); drawCircle(Yellow, 10.dp.toPx(), center) }

@Composable
private fun WorkerAvatar(task: SafetyTask, checked: Map<String, Boolean>, small: Boolean = false) {
    val s = if (small) 112.dp else 260.dp
    Box(Modifier.size(s).clip(RoundedCornerShape(8.dp)).background(Sandal.copy(.28f)), Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val k = size.minDimension / 260f
            fun p(v: Float) = v * k
            drawCircle(Color(0xFFB98462), p(28f), Offset(size.width / 2, p(70f)))
            drawRoundRect(Black, Offset(size.width / 2 - p(38f), p(102f)), Size(p(76f), p(86f)))
            drawLine(Black, Offset(size.width / 2 - p(28f), p(180f)), Offset(size.width / 2 - p(50f), p(236f)), p(15f), StrokeCap.Round)
            drawLine(Black, Offset(size.width / 2 + p(28f), p(180f)), Offset(size.width / 2 + p(50f), p(236f)), p(15f), StrokeCap.Round)
            drawLine(Black, Offset(size.width / 2 - p(42f), p(118f)), Offset(size.width / 2 - p(76f), p(160f)), p(13f), StrokeCap.Round)
            drawLine(Black, Offset(size.width / 2 + p(42f), p(118f)), Offset(size.width / 2 + p(76f), p(160f)), p(13f), StrokeCap.Round)
            if (checked["Helmet"] == true) drawArc(Yellow, 180f, 180f, true, Offset(size.width / 2 - p(34f), p(42f)), Size(p(68f), p(48f)))
            if (checked["Welding Goggles"] == true || checked["Goggles"] == true) drawRoundRect(Green, Offset(size.width / 2 - p(27f), p(66f)), Size(p(54f), p(12f)))
            if (checked["Gloves"] == true || checked["Insulated Gloves"] == true) {
                drawCircle(Yellow, p(10f), Offset(size.width / 2 - p(80f), p(163f)))
                drawCircle(Yellow, p(10f), Offset(size.width / 2 + p(80f), p(163f)))
            }
            if (checked["Boots"] == true) {
                drawRoundRect(Yellow, Offset(size.width / 2 - p(67f), p(230f)), Size(p(36f), p(14f)))
                drawRoundRect(Yellow, Offset(size.width / 2 + p(31f), p(230f)), Size(p(36f), p(14f)))
            }
            if (checked["Harness"] == true) {
                drawLine(Yellow, Offset(size.width / 2 - p(30f), p(106f)), Offset(size.width / 2 + p(30f), p(184f)), p(8f))
                drawLine(Yellow, Offset(size.width / 2 + p(30f), p(106f)), Offset(size.width / 2 - p(30f), p(184f)), p(8f))
            }
            task.gear.filter { checked[it] != true }.forEachIndexed { i, _ ->
                drawCircle(Red.copy(.75f), p(9f), Offset(size.width - p(28f), p(30f + i * 24f)))
            }
        }
    }
}

@Composable
private fun Chips(options: List<String>) { var selected by remember { mutableStateOf(options.first()) }; Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) { options.forEach { Text(it, Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(if (it == selected) Black else Paper).border(1.dp, Black, RoundedCornerShape(8.dp)).clickable { selected = it }.padding(9.dp), color = if (it == selected) Yellow else Black, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 12.sp) } } }

@Composable
private fun Badge(text: String) = Row(Modifier.clip(RoundedCornerShape(8.dp)).background(Yellow).padding(horizontal = 10.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.Badge, null, Modifier.size(18.dp), Black); Spacer(Modifier.width(6.dp)); Text(text, fontWeight = FontWeight.Bold) }

@Composable
private fun Stat(label: String, value: String) = Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) { Text(label, color = Color.DarkGray); Text(value, fontWeight = FontWeight.Black) }

@Composable
private fun Mini(label: String, value: String, mod: Modifier, color: Color = Black) = CardBlock(mod.heightIn(min = 86.dp)) { Text(value, fontWeight = FontWeight.Black, fontSize = 24.sp, color = color); Text(label, fontSize = 12.sp) }

@Composable
private fun WorkerRow(w: Worker, click: () -> Unit) = CardBlock(Modifier.clickable(onClick = click)) { Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.AccountCircle, null, Modifier.size(44.dp), Black); Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { Text(w.name, fontWeight = FontWeight.Black); Text("${w.task} - ${w.compliance}% compliant", color = Color.DarkGray) }; Text(w.score.toString(), fontWeight = FontWeight.Black, color = if (w.score >= 80) Green else Red) } }

@Composable
private fun Bar(label: String, value: Float) = Row(verticalAlignment = Alignment.CenterVertically) { Text(label, Modifier.width(40.dp), fontWeight = FontWeight.Bold); Box(Modifier.weight(1f).height(18.dp).clip(RoundedCornerShape(6.dp)).background(Color.LightGray)) { Box(Modifier.fillMaxWidth(value).height(18.dp).background(Green)) }; Text("${(value * 100).roundToInt()}%", Modifier.width(52.dp), textAlign = TextAlign.End) }

private fun compliance(task: SafetyTask, checked: Map<String, Boolean>): Int = ((checked.values.count { it }.toFloat() / task.gear.size) * 100).roundToInt()
private fun riskColor(risk: Int) = when { risk <= 30 -> Green; risk <= 70 -> Yellow; else -> Red }

@Composable
private fun ReadinessCard() = CardBlock {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.DoneAll, null, tint = Green)
        Spacer(Modifier.width(12.dp))
        Column {
            Text("Ready for Work", fontWeight = FontWeight.Black)
            Text("Health and shift verification complete.")
        }
    }
}

@Composable
private fun LanguageBanner() = CardBlock {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Translate, null, tint = Black)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text("Bilingual Mode", fontWeight = FontWeight.Black)
            Text("English + Hindi labels planned for all worker-facing safety flows.")
        }
        RiskBadge("EN/HI")
    }
}

@Composable
private fun RequirementStrip(text: String) = Row(
    Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Black)
        .padding(12.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Icon(Icons.Default.Verified, null, tint = Yellow)
    Spacer(Modifier.width(10.dp))
    Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
}

@Composable
private fun TodayShiftCard() = CardBlock {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.CalendarMonth, null, tint = Black, modifier = Modifier.size(38.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text("Shift Plan", fontWeight = FontWeight.Black, fontSize = 18.sp)
            Text("Site A | 09:00 AM - 06:00 PM | Weather clear")
        }
        RiskBadge("ACTIVE")
    }
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Mini("PPE", "4/4", Modifier.weight(1f), Green)
        Mini("Quiz", "Due", Modifier.weight(1f), Red)
        Mini("Talk", "Done", Modifier.weight(1f), Green)
    }
}

@Composable
private fun ComplianceSummary(task: SafetyTask, checked: Map<String, Boolean>) = CardBlock {
    val percent = compliance(task, checked)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.HealthAndSafety, null, tint = riskColor(100 - percent), modifier = Modifier.size(36.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text("Compliance Summary", fontWeight = FontWeight.Black)
            Text("${task.name}: $percent% PPE ready")
        }
        Text("$percent%", fontWeight = FontWeight.Black, fontSize = 24.sp, color = riskColor(100 - percent))
    }
}

@Composable
private fun HistoryRow(day: String, task: String, status: String, color: Color) = CardBlock {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(12.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(day, fontWeight = FontWeight.Black)
            Text(task, color = Color.DarkGray)
        }
        Text(status, fontWeight = FontWeight.Bold, color = color)
    }
}

@Composable
private fun EmergencyStrip(onEmergency: () -> Unit) = Row(
    Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Red)
        .clickable(onClick = onEmergency)
        .padding(14.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Icon(Icons.Default.Report, null, tint = Color.White)
    Spacer(Modifier.width(12.dp))
    Text("EMERGENCY SOS", color = Color.White, fontWeight = FontWeight.Black)
    Spacer(Modifier.weight(1f))
    Icon(Icons.Default.KeyboardArrowRight, null, tint = Color.White)
}

@Composable
private fun FilterRow(options: List<String>, selected: String, onSelect: (String) -> Unit) = Row(
    Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
) {
    options.forEach {
        val isSelected = it == selected
        Box(
            Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(if (isSelected) Black else Color.Transparent)
                .border(1.dp, Black, RoundedCornerShape(20.dp))
                .clickable { onSelect(it) }
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(it, color = if (isSelected) Yellow else Black, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SafetyAdvice(task: SafetyTask, checked: Map<String, Boolean>) = CardBlock {
    Text("Safety Advice", fontWeight = FontWeight.Black)
    val missing = task.gear.filter { checked[it] != true }
    if (missing.isEmpty()) {
        Text("You are fully protected for ${task.name}. Work safely!")
    } else {
        Text("Warning: Missing ${missing.joinToString(", ")}. High risk of ${task.injury}!")
    }
}

@Composable
private fun TrainingModule(title: String, duration: String, progress: Float, icon: ImageVector) = CardBlock {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, Modifier.size(32.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(duration, fontSize = 12.sp, color = Color.DarkGray)
        }
        Text("${(progress * 100).toInt()}%", fontWeight = FontWeight.Black)
    }
    LinearProgressIndicator(progress, Modifier.fillMaxWidth(), color = Green, trackColor = Color.LightGray)
}

@Composable
private fun FirstAid(title: String, desc: String) = CardBlock {
    Text(title, fontWeight = FontWeight.Black, color = Red)
    Text(desc)
}

@Composable
private fun SupervisorInsight() = CardBlock {
    Text("Team Insight", fontWeight = FontWeight.Black)
    Text("3 workers have not completed their PPE checklist. Send reminders?")
    Primary("SEND ALL REMINDERS") {}
}

@Composable
private fun HeatCell(title: String, sub: String, color: Color) = Row(
    Modifier.fillMaxWidth().padding(vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Box(Modifier.size(16.dp).clip(CircleShape).background(color))
    Spacer(Modifier.width(12.dp))
    Column {
        Text(title, fontWeight = FontWeight.Bold)
        Text(sub, fontSize = 12.sp, color = Color.DarkGray)
    }
}

@Composable
private fun ActionPlan(title: String, desc: String) = CardBlock {
    Text(title, fontWeight = FontWeight.Black)
    Text(desc)
}
