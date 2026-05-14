package com.example.manekelsa

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private val Green = Color(0xFF3F8E49)
private val DarkGreen = Color(0xFF246532)
private val LightGreen = Color(0xFFEAF5EA)
private val Cream = Color(0xFFFFFCF7)
private val Page = Color(0xFFF7F8F5)
private val TextDark = Color(0xFF202124)
private val Muted = Color(0xFF6E756E)
private const val PREFS = "mane_kelsa_prefs"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ManeKelsaApp() }
    }
}

data class AppUser(
    val name: String,
    val phone: String,
    val location: String,
    val password: String
)

data class Service(
    val name: String,
    val description: String,
    val color: Color,
    val shortName: String
)

data class Worker(
    val name: String,
    val service: String,
    val rating: String,
    val distance: String,
    val rate: String,
    val available: Boolean,
    val initials: String,
    val phone: String,
    val about: String,
    val slots: List<String>
)

data class Booking(
    val service: String,
    val worker: String,
    val date: String,
    val location: String,
    val status: String,
    val amount: String,
    val initials: String
)

data class ChatMessage(
    val text: String,
    val mine: Boolean,
    val time: String
)

private val services = listOf(
    Service("House Cleaning", "Daily cleaning, sweeping, mopping, dishes, etc.", Color(0xFF77B76A), "HC"),
    Service("Laundry", "Washing, ironing, folding clothes.", Color(0xFF4BA3D8), "LA"),
    Service("Cooking", "Cooking breakfast, lunch, dinner.", Color(0xFFFFB84D), "CO"),
    Service("Gardening", "Plant care, watering, cleaning yards.", Color(0xFF8BC46B), "GA"),
    Service("Plumbing", "Pipe repair, taps, blockage, etc.", Color(0xFF8072C7), "PL"),
    Service("Electrician", "Wiring, switches, fan repair, etc.", Color(0xFFFFC533), "EL"),
    Service("Carpentry", "Furniture repair, wood work, etc.", Color(0xFFB0794F), "CA")
)

private val workers = listOf(
    Worker("Lakshmi Bai", "House Cleaning", "4.6", "0.5 km away", "Rs. 300 - 500 per task", true, "LB", "9876543210", "I have 5 years of experience in house cleaning. I am reliable and hard working.", listOf("Today, 4:00 PM", "Tomorrow, 10:00 AM", "Tomorrow, 2:00 PM")),
    Worker("Ramesh Kumar", "Plumbing", "4.4", "1.2 km away", "Rs. 250 - 450 per task", true, "RK", "9876543211", "I repair taps, pipes, sinks, and household water issues.", listOf("Today, 6:00 PM", "Tomorrow, 9:00 AM", "Tomorrow, 5:00 PM")),
    Worker("Shanti Devi", "Cooking", "4.8", "0.8 km away", "Rs. 400 - 700 per task", true, "SD", "9876543212", "I cook homely food for breakfast, lunch, and dinner.", listOf("Today, 7:00 PM", "Tomorrow, 8:00 AM", "Tomorrow, 12:30 PM")),
    Worker("Mahesh Gowda", "Electrician", "4.5", "1.5 km away", "Rs. 300 - 600 per task", false, "MG", "9876543213", "I handle wiring, switches, fans, and small electrical repairs.", listOf("Tomorrow, 11:00 AM", "Tomorrow, 3:00 PM", "Friday, 10:00 AM"))
)

@Composable
fun ManeKelsaApp() {
    val context = LocalContext.current
    var user by remember { mutableStateOf(loadUser(context)) }
    val bookings = remember { mutableStateListOf<Booking>() }
    var selectedWorker by remember { mutableStateOf(workers.first()) }
    var latestBooking by remember { mutableStateOf<Booking?>(null) }
    val chats = remember { mutableStateMapOf<String, MutableList<ChatMessage>>() }

    fun saveAndUseUser(nextUser: AppUser) {
        saveUser(context, nextUser)
        user = nextUser
    }

    MaterialTheme {
        Surface(color = Page) {
            if (user == null) {
                AuthScreen(onAuthenticated = ::saveAndUseUser)
            } else {
                MainAppFlow(
                    user = user!!,
                    bookings = bookings,
                    selectedWorker = selectedWorker,
                    latestBooking = latestBooking,
                    messagesForWorker = { worker ->
                        chats.getOrPut(worker.phone) {
                            mutableStateListOf(
                                ChatMessage("Hello, I am available for ${worker.service.lowercase()}. What time is suitable?", false, "10:16 AM")
                            )
                        }
                    },
                    onSelectWorker = { selectedWorker = it },
                    onBookWorker = { worker, booking ->
                        selectedWorker = worker
                        latestBooking = booking
                        bookings.add(0, booking)
                    },
                    onLogout = {
                        clearUser(context)
                        user = null
                        bookings.clear()
                    }
                )
            }
        }
    }
}

@Composable
private fun MainAppFlow(
    user: AppUser,
    bookings: List<Booking>,
    selectedWorker: Worker,
    latestBooking: Booking?,
    messagesForWorker: (Worker) -> MutableList<ChatMessage>,
    onSelectWorker: (Worker) -> Unit,
    onBookWorker: (Worker, Booking) -> Unit,
    onLogout: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            AppScaffold(navController, "home") {
                HomeScreen(navController, user, onSelectWorker)
            }
        }
        composable("services") {
            AppScaffold(navController, "services") {
                ServicesScreen(navController, onSelectWorker)
            }
        }
        composable("post") {
            AppScaffold(navController, "post") {
                PostTaskScreen(navController, user, onBookWorker)
            }
        }
        composable("bookings") {
            AppScaffold(navController, "bookings") {
                BookingsScreen(navController, bookings)
            }
        }
        composable("chats") {
            AppScaffold(navController, "chats") {
                ChatsScreen(navController, selectedWorker, onSelectWorker)
            }
        }
        composable("chatDetail") {
            AppScaffold(navController, "chats") {
                ChatScreen(navController, user, selectedWorker, messagesForWorker(selectedWorker))
            }
        }
        composable("profile") {
            AppScaffold(navController, "profile") {
                ProfileScreen(user, bookings, onLogout)
            }
        }
        composable("worker") {
            WorkerProfileScreen(navController, user, selectedWorker, onBookWorker)
        }
        composable("confirmation") {
            ConfirmationScreen(navController, selectedWorker, latestBooking)
        }
    }
}

@Composable
private fun AuthScreen(onAuthenticated: (AppUser) -> Unit) {
    var isRegister by remember { mutableStateOf(true) }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .padding(22.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Mane-Kelsa", color = DarkGreen, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Text("Book trusted local help near you.", color = Muted, modifier = Modifier.padding(top = 6.dp, bottom = 24.dp))

        Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(if (isRegister) "Create Account" else "Login", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                if (isRegister) {
                    AuthField("Full name", name, { name = it })
                    AuthField("Location / Area", location, { location = it })
                }
                AuthField("Phone number", phone, { phone = it }, KeyboardType.Phone)
                AuthField("Password", password, { password = it }, KeyboardType.Password, true)
                if (error.isNotBlank()) {
                    Text(error, color = Color(0xFFD00000), fontSize = 13.sp)
                }
                Button(
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green),
                    shape = RoundedCornerShape(8.dp),
                    onClick = {
                        error = ""
                        if (phone.isBlank() || password.isBlank() || (isRegister && (name.isBlank() || location.isBlank()))) {
                            error = "Please fill all required details."
                            return@Button
                        }
                        if (isRegister) {
                            onAuthenticated(AppUser(name.trim(), phone.trim(), location.trim(), password))
                        } else {
                            val saved = loadUser(context)
                            if (saved?.phone == phone.trim() && saved.password == password) {
                                onAuthenticated(saved)
                            } else {
                                error = "No matching account found. Register first or check your password."
                            }
                        }
                    }
                ) {
                    Text(if (isRegister) "Register" else "Login")
                }
                TextButton(onClick = {
                    error = ""
                    isRegister = !isRegister
                }) {
                    Text(if (isRegister) "Already registered? Login" else "New user? Register", color = Green)
                }
            }
        }
    }
}

@Composable
private fun AuthField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    password: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = if (password) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None
    )
}

@Composable
private fun AppScaffold(
    navController: NavController,
    selectedRoute: String,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavigation(navController = navController, selectedRoute = selectedRoute) },
        content = content
    )
}

@Composable
private fun BottomNavigation(navController: NavController, selectedRoute: String) {
    val items = listOf(
        Triple("home", "Home", Icons.Filled.Home),
        Triple("bookings", "Bookings", Icons.Filled.DateRange),
        Triple("post", "Post Task", Icons.Filled.Add),
        Triple("chats", "Chats", Icons.Filled.Chat),
        Triple("profile", "Profile", Icons.Filled.Person)
    )

    NavigationBar(containerColor = Color.White) {
        items.forEach { (route, label, icon) ->
            NavigationBarItem(
                selected = selectedRoute == route,
                onClick = { navController.navigateSingleTop(route) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis, fontSize = 10.sp) }
            )
        }
    }
}

@Composable
private fun HomeScreen(
    navController: NavController,
    user: AppUser,
    onSelectWorker: (Worker) -> Unit,
    padding: PaddingValues = PaddingValues()
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Page).padding(padding),
        contentPadding = PaddingValues(bottom = 20.dp)
    ) {
        item {
            HomeHeader(user)
            Column(modifier = Modifier.padding(horizontal = 18.dp)) {
                SearchBox("Search for a service...")
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Popular Services", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    TextButton(onClick = { navController.navigateSingleTop("services") }) {
                        Text("View All", color = Green)
                    }
                }
                PopularServicesGrid(navController)
                Spacer(modifier = Modifier.height(18.dp))
                Text("Nearby Workers", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
        items(workers) { worker ->
            WorkerMiniCard(
                worker = worker,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp),
                onClick = {
                    onSelectWorker(worker)
                    navController.navigateSingleTop("worker")
                },
                onChat = {
                    onSelectWorker(worker)
                    navController.navigateSingleTop("chatDetail")
                }
            )
        }
    }
}

@Composable
private fun HomeHeader(user: AppUser) {
    Column(
        modifier = Modifier.fillMaxWidth().background(Green).padding(top = 22.dp, start = 18.dp, end = 18.dp, bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Menu, contentDescription = "Menu", tint = Color.White)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Mane-Kelsa", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Hi, ${user.name}", color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
            }
            Icon(Icons.Filled.Notifications, contentDescription = "Notifications", tint = Color.White)
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(LightGreen).padding(18.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            Character("HC", Color(0xFF77B76A), "Clean")
            Character("PL", Color(0xFF8072C7), "Plumb")
            Character("CO", Color(0xFFFFB84D), "Cook")
            Character("EL", Color(0xFFFFC533), "Repair")
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "Find trusted help around ${user.location}.",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.White,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun Character(initials: String, color: Color, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.size(58.dp).clip(CircleShape).background(color), contentAlignment = Alignment.Center) {
            Text(initials, color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(label, color = DarkGreen, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun SearchBox(placeholder: String) {
    Row(
        modifier = Modifier.fillMaxWidth().height(54.dp).clip(RoundedCornerShape(10.dp)).background(Color.White)
            .border(1.dp, Color(0xFFE2E5DF), RoundedCornerShape(10.dp)).padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Filled.Search, contentDescription = null, tint = Muted)
        Spacer(modifier = Modifier.width(10.dp))
        Text(placeholder, color = Muted, fontSize = 16.sp)
    }
}

@Composable
private fun PopularServicesGrid(navController: NavController) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.height(230.dp),
        userScrollEnabled = false,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(services.take(6)) { service ->
            ServiceTile(service = service, onClick = { navController.navigateSingleTop("services") })
        }
    }
}

@Composable
private fun ServiceTile(service: Service, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().aspectRatio(1f).clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ServiceBadge(service)
            Spacer(modifier = Modifier.height(8.dp))
            Text(service.name, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, maxLines = 2)
        }
    }
}

@Composable
private fun ServicesScreen(
    navController: NavController,
    onSelectWorker: (Worker) -> Unit,
    padding: PaddingValues = PaddingValues()
) {
    Column(modifier = Modifier.fillMaxSize().background(Cream).padding(padding)) {
        SimpleTopBar("All Services", navController)
        LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(services) { service ->
                ServiceRow(service = service, onClick = {
                    onSelectWorker(workers.firstOrNull { it.service == service.name } ?: workers.first())
                    navController.navigateSingleTop("worker")
                })
            }
        }
    }
}

@Composable
private fun ServiceRow(service: Service, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            ServiceBadge(service)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(service.name, fontWeight = FontWeight.Bold)
                Text(service.description, color = Muted, fontSize = 13.sp)
            }
            Icon(Icons.Filled.KeyboardArrowRight, contentDescription = null, tint = Muted)
        }
    }
}

@Composable
private fun ServiceBadge(service: Service) {
    Box(
        modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)).background(service.color.copy(alpha = 0.18f)),
        contentAlignment = Alignment.Center
    ) {
        Text(service.shortName, color = service.color, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
private fun PostTaskScreen(
    navController: NavController,
    user: AppUser,
    onBookWorker: (Worker, Booking) -> Unit,
    padding: PaddingValues = PaddingValues()
) {
    var service by remember { mutableStateOf("House Cleaning") }
    var details by remember { mutableStateOf("") }
    var selectedSlot by remember { mutableStateOf(workers.first().slots.first()) }
    var budget by remember { mutableStateOf("400") }
    val worker = workers.firstOrNull { it.service == service } ?: workers.first()
    val activeSlot = if (selectedSlot in worker.slots) selectedSlot else worker.slots.first()

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Cream).padding(padding),
        contentPadding = PaddingValues(bottom = 18.dp)
    ) {
        item {
            SimpleTopBar("Post a Task", navController)
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("What do you need help with?", fontWeight = FontWeight.Bold)
                EditableField("Service", service, { service = it })
                Text("Task Details", fontWeight = FontWeight.Bold)
                EditableField("Describe your task", details, { details = it }, tall = true)
                Text("Location", fontWeight = FontWeight.Bold)
                EditableField("Your Locality / Area", user.location, {}, leading = Icons.Filled.LocationOn, readOnly = true)
                Text("Preferred Date & Time", fontWeight = FontWeight.Bold)
                SlotPicker(slots = worker.slots, selectedSlot = activeSlot, onSelected = { selectedSlot = it })
                Text("Budget (Rs.)", fontWeight = FontWeight.Bold)
                EditableField("Enter your budget", budget, { budget = it }, keyboardType = KeyboardType.Number)
                Button(
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green),
                    shape = RoundedCornerShape(8.dp),
                    onClick = {
                        val booking = Booking(service, worker.name, activeSlot, user.location, "Pending", "Rs. $budget", worker.initials)
                        onBookWorker(worker, booking)
                        navController.navigateSingleTop("confirmation")
                    }
                ) {
                    Text("Post Task")
                }
            }
        }
    }
}

@Composable
private fun EditableField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    tall: Boolean = false,
    leading: ImageVector? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    readOnly: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        modifier = Modifier.fillMaxWidth().height(if (tall) 120.dp else 58.dp),
        label = { Text(label) },
        leadingIcon = leading?.let { icon -> { Icon(icon, contentDescription = null) } },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        readOnly = readOnly,
        maxLines = if (tall) 4 else 1
    )
}

@Composable
private fun SlotPicker(
    slots: List<String>,
    selectedSlot: String,
    onSelected: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        slots.forEach { slot ->
            val selected = slot == selectedSlot
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (selected) LightGreen else Color.White)
                    .border(
                        width = 1.dp,
                        color = if (selected) Green else Color(0xFFE7E8E2),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable { onSelected(slot) }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.DateRange, contentDescription = null, tint = if (selected) Green else Muted)
                Spacer(modifier = Modifier.width(10.dp))
                Text(slot, color = if (selected) DarkGreen else TextDark, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun BookingsScreen(
    navController: NavController,
    bookings: List<Booking>,
    padding: PaddingValues = PaddingValues()
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    Column(modifier = Modifier.fillMaxSize().background(Cream).padding(padding)) {
        ScreenTitle("My Bookings")
        TabRow(selectedTabIndex = selectedTab, containerColor = Cream, contentColor = Green) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Upcoming") })
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Completed") })
        }
        if (bookings.isEmpty()) {
            EmptyState("No bookings yet", "Open a worker profile or post a task to create your first booking.")
        } else {
            LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(bookings) { booking ->
                    BookingCard(booking = booking, onClick = { navController.navigateSingleTop("confirmation") })
                }
            }
        }
    }
}

@Composable
private fun BookingCard(booking: Booking, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(modifier = Modifier.padding(14.dp)) {
            Avatar(booking.initials, Green)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(booking.service, fontWeight = FontWeight.Bold)
                Text(booking.worker, color = Muted, fontSize = 13.sp)
                Text(booking.date, color = Muted, fontSize = 13.sp)
                Text(booking.location, color = Muted, fontSize = 13.sp)
                Text(booking.status, color = if (booking.status == "Confirmed") Green else Color(0xFFE0A52F), fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ChatsScreen(
    navController: NavController,
    selectedWorker: Worker,
    onSelectWorker: (Worker) -> Unit,
    padding: PaddingValues = PaddingValues()
) {
    Column(modifier = Modifier.fillMaxSize().background(Cream).padding(padding)) {
        ScreenTitle("Chats")
        LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(workers) { worker ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onSelectWorker(worker)
                            navController.navigateSingleTop("chatDetail")
                        },
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Avatar(worker.initials, Green)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(worker.name, fontWeight = FontWeight.Bold)
                            Text(
                                if (worker == selectedWorker) "Selected conversation" else "Tap to chat about ${worker.service.lowercase()}",
                                color = Muted,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(Icons.Filled.KeyboardArrowRight, contentDescription = null, tint = Muted)
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatScreen(
    navController: NavController,
    user: AppUser,
    worker: Worker,
    messages: MutableList<ChatMessage>,
    padding: PaddingValues = PaddingValues()
) {
    var input by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(Cream).padding(padding)) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
            }
            Avatar(worker.initials, Green)
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(worker.name, fontWeight = FontWeight.Bold)
                Text(if (worker.available) "Online" else "Busy", color = if (worker.available) Green else Color(0xFFD00000), fontSize = 12.sp)
            }
        }
        LazyColumn(
            modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                MessageBubble(message.text, message.mine, message.time)
            }
        }
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Type a message...") },
                singleLine = true,
                shape = RoundedCornerShape(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (input.isNotBlank()) {
                        messages.add(ChatMessage(input.trim(), true, "Now"))
                        messages.add(ChatMessage("Okay ${user.name}, I will confirm the timing.", false, "Now"))
                        input = ""
                    }
                },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Green),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.size(48.dp)
            ) {
                Icon(Icons.Filled.Send, contentDescription = "Send")
            }
        }
    }
}

@Composable
private fun MessageBubble(message: String, mine: Boolean, time: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start) {
        Column(
            modifier = Modifier.fillMaxWidth(0.72f).clip(RoundedCornerShape(12.dp))
                .background(if (mine) LightGreen else Color.White).padding(12.dp)
        ) {
            Text(message, color = TextDark)
            Text(time, color = Muted, fontSize = 11.sp, modifier = Modifier.align(Alignment.End))
        }
    }
}

@Composable
private fun WorkerProfileScreen(
    navController: NavController,
    user: AppUser,
    worker: Worker,
    onBookWorker: (Worker, Booking) -> Unit
) {
    var selectedSlot by remember(worker.phone) { mutableStateOf(worker.slots.first()) }

    Column(modifier = Modifier.fillMaxSize().background(Cream)) {
        SimpleTopBar("Worker Profile", navController)
        LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Avatar(worker.initials, Green, 96)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(worker.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text(worker.service, color = Muted)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFFFC533), modifier = Modifier.size(18.dp))
                        Text(" ${worker.rating} (52 ratings)   ")
                        Icon(Icons.Filled.LocationOn, contentDescription = null, tint = Muted, modifier = Modifier.size(18.dp))
                        Text(" ${worker.distance}")
                    }
                }
            }
            item { InfoSection("About", worker.about) }
            item {
                Text("Skills", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SkillChip(worker.service)
                    SkillChip("Verified")
                    SkillChip("Local")
                }
            }
            item {
                Text("Rate (Rs.)", fontWeight = FontWeight.Bold)
                Text(worker.rate, color = Muted)
                Spacer(modifier = Modifier.height(14.dp))
                Text("Available Booking Slots", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                SlotPicker(slots = worker.slots, selectedSlot = selectedSlot, onSelected = { selectedSlot = it })
                Spacer(modifier = Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Green),
                        shape = RoundedCornerShape(8.dp),
                        onClick = {
                            val booking = Booking(worker.service, worker.name, selectedSlot, user.location, "Confirmed", worker.rate, worker.initials)
                            onBookWorker(worker, booking)
                            navController.navigateSingleTop("confirmation")
                        }
                    ) {
                        Text("Book Now")
                    }
                    Button(
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
                        shape = RoundedCornerShape(8.dp),
                        onClick = { navController.navigateSingleTop("chatDetail") }
                    ) {
                        Icon(Icons.Filled.Chat, contentDescription = null)
                        Text(" Chat")
                    }
                }
            }
        }
    }
}

@Composable
private fun ConfirmationScreen(
    navController: NavController,
    worker: Worker,
    booking: Booking?
) {
    val activeBooking = booking ?: Booking(worker.service, worker.name, "Tomorrow, 10:00 AM", "Your location", "Confirmed", worker.rate, worker.initials)

    Column(
        modifier = Modifier.fillMaxSize().background(Cream).padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Green, modifier = Modifier.size(96.dp))
        Spacer(modifier = Modifier.height(20.dp))
        Text("Booking Confirmed!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("${activeBooking.worker} has accepted your task.", color = Muted, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp), colors = CardDefaults.cardColors(Color.White)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Booking Details", fontWeight = FontWeight.Bold)
                DetailRow("Service", activeBooking.service)
                DetailRow("Date & Time", activeBooking.date)
                DetailRow("Location", activeBooking.location)
                DetailRow("Amount", activeBooking.amount)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        WorkerMiniCard(worker = worker, onClick = { navController.navigateSingleTop("worker") }, onChat = { navController.navigateSingleTop("chatDetail") })
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green),
            shape = RoundedCornerShape(8.dp),
            onClick = { navController.navigateSingleTop("bookings") }
        ) {
            Text("View Booking")
        }
        TextButton(onClick = { navController.navigateSingleTop("home") }) {
            Text("Back to Home", color = Green)
        }
    }
}

@Composable
private fun ProfileScreen(user: AppUser, bookings: List<Booking>, onLogout: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Cream).padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ScreenTitle("Profile")
        Avatar(user.initials(), Green, 96)
        Spacer(modifier = Modifier.height(12.dp))
        Text(user.name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(user.phone, color = Muted)
        Text(user.location, color = Muted)
        Spacer(modifier = Modifier.height(24.dp))
        InfoSection("Account Details", "Name: ${user.name}\nPhone: ${user.phone}\nLocation: ${user.location}")
        Spacer(modifier = Modifier.height(14.dp))
        InfoSection("Your Activity", "Bookings made in this session: ${bookings.size}")
        Spacer(modifier = Modifier.height(18.dp))
        Button(
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD94747)),
            shape = RoundedCornerShape(8.dp),
            onClick = onLogout
        ) {
            Text("Logout")
        }
    }
}

@Composable
private fun WorkerMiniCard(
    worker: Worker,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onChat: () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar(worker.initials, Green)
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(worker.name, fontWeight = FontWeight.Bold)
                    Text(worker.service, color = Muted, fontSize = 13.sp)
                    Text("${worker.rating} rating | ${worker.distance}", color = Muted, fontSize = 12.sp)
                }
                Text(if (worker.available) "Available" else "Busy", color = if (worker.available) Green else Color(0xFFD00000), fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                TextButton(onClick = onChat) {
                    Icon(Icons.Filled.Chat, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp))
                    Text(" Chat", color = Green)
                }
                TextButton(onClick = onClick) {
                    Icon(Icons.Filled.Call, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp))
                    Text(" Book", color = Green)
                }
            }
        }
    }
}

@Composable
private fun EmptyState(title: String, body: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, fontWeight = FontWeight.Bold, fontSize = 20.sp, textAlign = TextAlign.Center)
        Text(body, color = Muted, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
private fun Avatar(initials: String, color: Color, size: Int = 52) {
    Box(modifier = Modifier.size(size.dp).clip(CircleShape).background(color.copy(alpha = 0.9f)), contentAlignment = Alignment.Center) {
        Text(initials, color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size / 3).sp)
    }
}

@Composable
private fun SkillChip(text: String) {
    Box(modifier = Modifier.clip(RoundedCornerShape(18.dp)).background(LightGreen).padding(horizontal = 12.dp, vertical = 8.dp)) {
        Text(text, color = DarkGreen, fontSize = 12.sp)
    }
}

@Composable
private fun InfoSection(title: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(Color.White)) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(body, color = Muted, fontSize = 14.sp)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted)
        Text(value, color = TextDark, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End)
    }
}

@Composable
private fun ScreenTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 16.dp),
        textAlign = TextAlign.Center,
        color = DarkGreen,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SimpleTopBar(title: String, navController: NavController) {
    TopAppBar(
        title = {
            Text(title, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = DarkGreen, fontWeight = FontWeight.Bold)
        },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = { Spacer(modifier = Modifier.width(48.dp)) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Cream)
    )
}

private fun saveUser(context: Context, user: AppUser) {
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        .edit()
        .putString("name", user.name)
        .putString("phone", user.phone)
        .putString("location", user.location)
        .putString("password", user.password)
        .apply()
}

private fun loadUser(context: Context): AppUser? {
    val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
    val name = prefs.getString("name", null) ?: return null
    val phone = prefs.getString("phone", null) ?: return null
    val location = prefs.getString("location", null) ?: return null
    val password = prefs.getString("password", null) ?: return null
    return AppUser(name, phone, location, password)
}

private fun clearUser(context: Context) {
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
}

private fun AppUser.initials(): String {
    return name.split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }
        .ifBlank { "U" }
}

private fun NavController.navigateSingleTop(route: String) {
    navigate(route) {
        launchSingleTop = true
        restoreState = true
        popUpTo(graph.startDestinationId) {
            saveState = true
        }
    }
}
