package com.example.bus

import androidx.compose.foundation.shape.CutCornerShape
import java.util.Calendar
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.*
import java.util.Locale
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.items
import java.text.SimpleDateFormat
import java.util.Date
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import kotlinx.coroutines.flow.collectLatest
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "user") {
                composable("user") { userinterface(navController) }
                composable("book") { booking(navController) }
                composable("trainticket") { }
                composable("metroticket") { }
                composable("help") { Help(navController) }
                composable("booking") { Bookings(navController) }
                composable("myaccount") { myaccount(navController) }
                composable("busbooking") { busticketbooking(navController) }
            }
        }
    }
}

@Composable
fun userinterface(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var sign by remember { mutableStateOf(false) }
    var option by remember { mutableStateOf("") }
    var check by remember { mutableStateOf(false) }

    // ✅ FIXED: Simplified nested Box/Column structure
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center // Centers all content vertically
    ) {
        Text(
            text = "BlueBus: Trusted Booking for Every Trip ",
            fontSize = 29.sp,
            color = Color.DarkGray,
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(12.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))

        Image(
            // NOTE: R.drawable.bblue must exist in your res/drawable directory
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "BlueBus Logo",
            modifier = Modifier
                .size(height = 250.dp, width = 550.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = "Travel Smarter.Travel Happier.Travel BlueBus",
            modifier = Modifier.padding(14.dp),
            fontSize = 20.sp,
            color = Color.DarkGray,
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic
        )
        Text(
            "Email",
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            fontSize = 17.sp,
        )
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            value = username,
            shape = CircleShape,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.DarkGray,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            onValueChange = { username = it },
            label = { Text("enter email....") }
        )
        Text(
            "Password",
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            fontSize = 17.sp
        )
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                unfocusedTextColor = Color.Black
            ),
            value = password,
            shape = CircleShape,
            onValueChange = { password = it },
            label = { Text("enter password....") },
            // ✅ FIXED: Renamed eyebutton to isPasswordVisible for clarity
            visualTransformation = if (!isPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        Icons.Default.RemoveRedEye,
                        contentDescription = "Toggle password visibility"
                    )
                }
            }
        )
        Row() {
            Checkbox(
                checked = check,
                onCheckedChange = { check = !check })
            Column() {
                Spacer(modifier = Modifier.height(15.dp))
                Text("accept terms and privacy ", color = Color.DarkGray)
            }
        }

        if (!sign) {
            option = "Sign Up"
        } else {
            option = "Sign In"
        }
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(17.dp),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.White,
                containerColor = Color.Black
            ),
            onClick = {
                // Login logic here
                navController.navigate("book")
            }
        ) {
            Text(option, fontSize = 16.sp)
        }
        Text(
            text = "------------------------ OR ------------------------",
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Google Button
        Button(
            onClick = { /* Handle click event */ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 17.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // NOTE: R.drawable.google_color must exist in your res/drawable directory

                Text("Continue with Google")
                Spacer(Modifier.size(8.dp))
                Icon(
                    painter = painterResource(id = R.drawable.google_color),
                    contentDescription = "google",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Text(
            text = "Already have an account? login",
            color = Color.Gray,
            modifier = Modifier.clickable { sign = !sign })
    }
}

@Composable
fun booking(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        var bottomindex by remember { mutableIntStateOf(0) }
        var topindex by remember { mutableIntStateOf(0) }
        val bottom = listOf("Home", "Bookings", "Help", "My Account")
        val top = listOf("Bus Ticket", "Train Ticket", "Metro Ticket")
        Scaffold(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            bottomBar = {
                NavigationBar {
                    bottom.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            icon = {
                                when (tab) {
                                    "Home" -> Icon(
                                        Icons.Default.Home,
                                        contentDescription = "home",
                                        tint = Color.Black
                                    )

                                    "Bookings" -> Icon(
                                        Icons.Default.FormatLineSpacing,
                                        contentDescription = "booking", tint = Color.Black
                                    )

                                    "Help" -> Icon(Icons.Default.Help, contentDescription = "help")
                                    "My Account" -> Icon(
                                        Icons.Default.AccountCircle,
                                        contentDescription = "acoount", tint = Color.Gray
                                    )
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = Color.LightGray
                            ),
                            label = { Text(tab) },
                            selected = bottomindex == index,
                            onClick = { bottomindex = index }
                        )
                    }
                }
                when (bottomindex) {
                    2 -> navController.navigate("help")
                    1 -> navController.navigate("booking")
                    3 -> navController.navigate("myaccount")

                }
            }

        ) { innerpadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerpadding)
            ) {
                TabRow(selectedTabIndex = topindex) {

                    top.forEachIndexed { index, title ->
                        Tab(
                            text = { Text(title, color = Color.Black) },
                            icon = {
                                when (title) {
                                    "Bus Ticket" -> Icon(
                                        Icons.Default.DirectionsBus,
                                        contentDescription = "busticket",
                                        tint = if (topindex == index) Color.DarkGray else Color.Black
                                    )

                                    "Train Ticket" -> Icon(
                                        Icons.Default.Train,
                                        contentDescription = "trainticket",
                                        tint = if (topindex == index) Color.DarkGray else Color.Black
                                    )

                                    "Metro Ticket" -> Icon(
                                        Icons.Default.DirectionsTransitFilled,
                                        contentDescription = "metroticket",
                                        tint = if (topindex == index) Color.DarkGray else Color.Black
                                    )

                                }
                            },
                            selected = topindex == index,
                            onClick = {
                                topindex = index

                            }

                        )

                    }
                }
            }
            when (topindex) {
                0 -> Bus_ticket()
                1 -> Train_ticket()
                2 -> Metro_ticket()
            }


        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Bus_ticket() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { bb(navController) }
        composable("bb") { busticketbooking(navController) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun bb(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.height(82.dp))
        Text(
            "Bus Ticket:",
            fontSize = 27.sp,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold
        )


    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        var startdestination by remember { mutableStateOf("") }
        var enddestination by remember { mutableStateOf("") }
        val places = listOf(
            "Chennai",
            "Coimbatore",
            "Madurai",
            "Salem",
            "Tiruchirappalli",
            "Erode",
            "Vellore",
            "Thanjavur",
            "Dindigul",
            "Thoothukudi",
            "Nagercoil",
            "Thisaiyanvillai"
        )
        val filter1 = places.filter { it.contains(startdestination, ignoreCase = true) }
        val filter2 = places.filter { it.contains(enddestination, ignoreCase = true) }

        var show1 by remember { mutableStateOf(false) }
        var show2 by remember { mutableStateOf(false) }
        Spacer(Modifier.height(105.dp))
        OutlinedTextField(
            value = startdestination,
            onValueChange = {
                startdestination = it
                show1 = it.isNotEmpty()
            },
            label = { Text("Start:") },
            shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp, vertical = 4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    Icons.Default.DirectionsBus,
                    contentDescription = "bus"

                )
            })
        if (show1) {
            LazyColumn() {
                items(filter1) { item ->
                    Text(
                        item,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                startdestination = item
                                show1 = false
                            },
                        color = Color.Gray
                    )
                    Divider()
                }
            }
        }
        OutlinedButton(
            onClick = {
                val temp = startdestination
                startdestination = enddestination
                enddestination = temp
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 125.dp, vertical = 7.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            Icon(
                imageVector = Icons.Default.SwapVert,
                contentDescription = "swap", modifier = Modifier.size(25.dp)
            )
        }
        OutlinedTextField(
            value = enddestination,
            onValueChange = {
                enddestination = it
                show2 = it.isNotEmpty()
            },
            label = { Text("End:") }, shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    Icons.Default.DirectionsBus,
                    contentDescription = "bus",
                )
            }
        )
        if (show2) {
            LazyColumn() {
                items(filter2) { item ->
                    Text(
                        item,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                enddestination = item
                                show2 = false
                            },
                        color = Color.Gray
                    )
                    Divider()
                }
            }
        }
        var date by remember { mutableStateOf("") }
        var showPicker by remember { mutableStateOf(false) }

        // Initialize DatePickerState
        val calendar = Calendar.getInstance()
        val datePickerState = remember {
            DatePickerState(
                yearRange = 2024..2026,
                initialSelectedDateMillis = calendar.timeInMillis,
                locale = Locale.getDefault()
            )
        }
        LaunchedEffect(datePickerState) {
            snapshotFlow { datePickerState.selectedDateMillis }.collectLatest { millis ->
                if (millis != null) {
                    date =
                        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(
                            Date(
                                millis
                            )
                        )
                }
            }
        }
        if (showPicker) {
            Dialog(onDismissRequest = { showPicker = false }) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    tonalElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Select Date", style = MaterialTheme.typography.titleMedium)
                        DatePicker(state = datePickerState)

                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 15.dp)
                        ) {
                            TextButton(onClick = { showPicker = false }) {
                                Text("Cancel")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = { showPicker = false }) {
                                Text("OK")
                            }
                        }
                    }
                }
            }
        }

        // 🔹 Text field with clickable calendar icon
        OutlinedTextField(
            value = date,
            onValueChange = { },
            shape = CircleShape,
            label = { Text("Select Date") },
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = "calendar",
                    modifier = Modifier.clickable { showPicker = true }
                )
            }
        )


        // 4. Show DatePicker when clicked


        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            var women by remember { mutableStateOf(false) }
            Text(
                "Booking for Women",
                color = Color.Gray,
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp,
                textAlign = TextAlign.Start
            )
            Spacer(Modifier.width(12.dp))

            Switch(
                checked = women,
                onCheckedChange = { women = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFFCA69FF),          // thumb color when ON
                    uncheckedThumbColor = Color.Black,         // thumb color when OFF
                    checkedTrackColor = Color(0xFFFFC0CB),   // track color when ON
                    uncheckedTrackColor = Color.LightGray// track color when OFF
                ),
                modifier = Modifier.scale(1.0f)
            )
            Spacer(modifier = Modifier.width(12.dp))
            OutlinedButton(
                onClick = { navController.navigate("bb") },
                modifier = Modifier.size(width = 95.dp, height = 50.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black
                )
            ) {
                Text("Book", fontSize = 16.sp, fontStyle = FontStyle.Italic)
            }
        }
        Spacer(modifier = Modifier.height(13.dp))
        Text(
            text = "Trusted by 1M users", fontSize = 35.sp, fontStyle = FontStyle.Italic,
            color = Color.DarkGray
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth()
                .background(Color.Black, shape = RoundedCornerShape(5)),
            contentAlignment = Alignment.TopCenter
        ) {
            Image(
                painter = painterResource(id = R.drawable.blue),
                contentDescription = "blue",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun Train_ticket() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { tt(navController) }
        composable("tt") { trainbooking(navController) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun tt(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.height(82.dp))
        Text(
            "Train Ticket:",
            fontSize = 27.sp,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold
        )
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        var startdestination by remember { mutableStateOf("") }
        var enddestination by remember { mutableStateOf("") }
        val places = listOf(
            "Chennai",
            "Coimbatore",
            "Madurai",
            "Salem",
            "Tiruchirappalli",
            "Erode",
            "Vellore",
            "Thanjavur",
            "Dindigul",
            "Thoothukudi",
            "Nagercoil",
            "Kanniyakumari"
        )
        val filter1 = places.filter { it.contains(startdestination, ignoreCase = true) }
        val filter2 = places.filter { it.contains(enddestination, ignoreCase = true) }

        var show1 by remember { mutableStateOf(false) }
        var show2 by remember { mutableStateOf(false) }
        Spacer(Modifier.height(105.dp))
        OutlinedTextField(
            value = startdestination,
            onValueChange = {
                startdestination = it
                show1 = it.isNotEmpty()
            },
            label = { Text("Start:") },
            shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp, vertical = 4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    Icons.Default.Train,
                    contentDescription = "bus"
                )
            })
        if (show1) {
            LazyColumn() {
                items(filter1) { item ->
                    Text(
                        item,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                startdestination = item
                                show1 = false
                            },
                        color = Color.Gray
                    )
                    Divider()
                }
            }
        }
        OutlinedButton(
            onClick = {
                val temp = startdestination
                startdestination = enddestination
                enddestination = temp
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 125.dp, vertical = 7.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            Icon(
                imageVector = Icons.Default.SwapVert,
                contentDescription = "swap", modifier = Modifier.size(25.dp)
            )
        }
        OutlinedTextField(
            value = enddestination,
            onValueChange = {
                enddestination = it
                show2 = it.isNotEmpty()
            },
            label = { Text("End:") }, shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    Icons.Default.Train,
                    contentDescription = "bus",
                )
            }
        )
        if (show2) {
            LazyColumn() {
                items(filter2) { item ->
                    Text(
                        item,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                enddestination = item
                                show2 = false
                            },
                        color = Color.Gray
                    )
                    Divider()
                }
            }
        }
        var date by remember { mutableStateOf("") }
        var showPicker by remember { mutableStateOf(false) }

        // Initialize DatePickerState
        val calendar = Calendar.getInstance()
        val datePickerState = remember {
            DatePickerState(
                yearRange = 2024..2026,
                initialSelectedDateMillis = calendar.timeInMillis,
                locale = Locale.getDefault()
            )
        }

        // Observe changes in selectedDateMillis
        LaunchedEffect(datePickerState) {
            snapshotFlow { datePickerState.selectedDateMillis }.collectLatest { millis ->
                if (millis != null) {
                    date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(millis))
                }
            }
        }

        // 🔹 Show Date Picker Dialog when icon clicked
        if (showPicker) {
            Dialog(onDismissRequest = { showPicker = false }) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    tonalElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Select Date", style = MaterialTheme.typography.titleMedium)
                        DatePicker(state = datePickerState)

                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 15.dp)
                        ) {
                            TextButton(onClick = { showPicker = false }) {
                                Text("Cancel")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = { showPicker = false }) {
                                Text("OK")
                            }
                        }
                    }
                }
            }
        }
        OutlinedTextField(
            value = date,
            onValueChange = { },
            shape = CircleShape,
            label = { Text("Select Date") },
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = "calendar",
                    modifier = Modifier.clickable { showPicker = true }
                )
            }
        )
        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { navController.navigate("tt") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 7.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black
                )
            ) {
                Text("Book", fontSize = 16.sp, fontStyle = FontStyle.Italic)
            }
        }
        Spacer(modifier = Modifier.height(13.dp))
        Text(
            text = "Trusted by 1M users", fontSize = 35.sp, fontStyle = FontStyle.Italic,
            color = Color.DarkGray
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth()
                .background(Color.Black, shape = RoundedCornerShape(5)),
            contentAlignment = Alignment.TopCenter
        ) {
            Image(
                painter = painterResource(id = R.drawable.express_train),
                contentDescription = "b",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Metro_ticket() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.height(82.dp))
        Text(
            "Metro Ticket:",
            fontSize = 27.sp,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold
        )
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        var startdestination by remember { mutableStateOf("") }
        var enddestination by remember { mutableStateOf("") }
        val places = listOf(
            "Saidapet",
            "Guindy",
            "Meenambakkam",
            "Chennai International Airport",
            "Egmore",
            "Nehru Park",
            "Kilpauk Medical College",
            "Anna Nagar East",
            "Anna Nagar Tower",
            "Thirumangalam",
            "Koyambedu",
            "Puratchi Thalaivi Dr. J. Jayalalithaa CMBT",
            "Arumbakkam",
            "Vadapalani",
            "Ashok Nagar",
            "St. Thomas Mount"
        )
        val filter1 = places.filter { it.contains(startdestination, ignoreCase = true) }
        val filter2 = places.filter { it.contains(enddestination, ignoreCase = true) }

        var show1 by remember { mutableStateOf(false) }
        var show2 by remember { mutableStateOf(false) }
        Spacer(Modifier.height(105.dp))
        OutlinedTextField(
            value = startdestination,
            onValueChange = {
                startdestination = it
                show1 = it.isNotEmpty()
            },
            label = { Text("Start:") },
            shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp, vertical = 4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    Icons.Default.DirectionsBus,
                    contentDescription = "bus"

                )
            })
        if (show1) {
            LazyColumn() {
                items(filter1) { item ->
                    Text(
                        item,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                startdestination = item
                                show1 = false
                            },
                        color = Color.Gray
                    )
                    Divider()
                }
            }
        }
        OutlinedButton(
            onClick = {
                val temp = startdestination
                startdestination = enddestination
                enddestination = temp
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 125.dp, vertical = 7.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            Icon(
                imageVector = Icons.Default.SwapVert,
                contentDescription = "swap", modifier = Modifier.size(25.dp)
            )
        }
        OutlinedTextField(
            value = enddestination,
            onValueChange = {
                enddestination = it
                show2 = it.isNotEmpty()
            },
            label = { Text("End:") }, shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    Icons.Default.DirectionsBus,
                    contentDescription = "bus",
                )
            }
        )
        if (show2) {
            LazyColumn() {
                items(filter2) { item ->
                    Text(
                        item,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                enddestination = item
                                show2 = false
                            },
                        color = Color.Gray
                    )
                    Divider()
                }
            }
        }
        var date by remember { mutableStateOf("") }
        var showPicker by remember { mutableStateOf(false) }

        // Initialize DatePickerState
        val calendar = Calendar.getInstance()
        val datePickerState = remember {
            DatePickerState(
                yearRange = 2024..2026,
                initialSelectedDateMillis = calendar.timeInMillis,
                locale = Locale.getDefault()
            )
        }

        // Observe changes in selectedDateMillis
        LaunchedEffect(datePickerState) {
            snapshotFlow { datePickerState.selectedDateMillis }.collectLatest { millis ->
                if (millis != null) {
                    date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(millis))
                }
            }
        }

        // 🔹 Show Date Picker Dialog when icon clicked
        if (showPicker) {
            Dialog(onDismissRequest = { showPicker = false }) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    tonalElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Select Date", style = MaterialTheme.typography.titleMedium)
                        DatePicker(state = datePickerState)

                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 15.dp)
                        ) {
                            TextButton(onClick = { showPicker = false }) {
                                Text("Cancel")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = { showPicker = false }) {
                                Text("OK")
                            }
                        }
                    }
                }
            }
        }

        // 🔹 Text field with clickable calendar icon
        OutlinedTextField(
            value = date,
            onValueChange = { },
            shape = CircleShape,
            label = { Text("Select Date") },
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Black,
                cursorColor = Color.Blue,
                focusedLabelColor = Color.Blue,
                unfocusedLabelColor = Color.DarkGray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = "calendar",
                    modifier = Modifier.clickable { showPicker = true }
                )
            }
        )
        var x by remember { mutableStateOf(false) }
        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { x = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black
                )
            ) {
                Text("Book", fontSize = 16.sp, fontStyle = FontStyle.Italic)
            }
        }
        if (x) {
            Row(
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { x = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color.Black
                    )
                ) {
                    Row(
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Pay RS:32", fontSize = 16.sp, fontStyle = FontStyle.Italic)
                        Spacer(Modifier.width(9.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.google_color),
                            contentDescription = "google",
                            tint = Color.Unspecified, modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(13.dp))
        Text(
            text = "Trusted by 1M users", fontSize = 35.sp, fontStyle = FontStyle.Italic,
            color = Color.DarkGray
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth()
                .background(Color.Black, shape = RoundedCornerShape(5)),
            contentAlignment = Alignment.TopCenter
        ) {
            Image(
                painter = painterResource(id = R.drawable.metro_train),
                contentDescription = "blue",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Help(navController: NavController) {
    var bottomsheet by remember { mutableStateOf(false) }
    val expand = rememberModalBottomSheetState()
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {

        Row {
            Text(
                text = "   Help...",
                fontSize = 35.sp,
                color = Color.Black,
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.SemiBold,
                fontStyle = FontStyle.Italic
            )
            Spacer(Modifier.width(125.dp))
            Column {
                Spacer(Modifier.height(27.dp))
                Text("Language ::", fontSize = 15.sp)
            }
            Spacer(Modifier.width(8.dp))
            Column {
                Spacer(Modifier.height(25.dp))
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = "language",
                    modifier = Modifier.clickable { bottomsheet = true })
            }
        }
        HorizontalDivider(Modifier.padding(12.dp), color = Color.DarkGray)
        Row {
            Text(
                "     need help with this trip??", fontSize = 15.sp,
                color = Color.Black,
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.width(130.dp))
            Text(
                "view all", fontSize = 15.sp,
                color = Color.Blue,
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.SemiBold,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable {}
            )
        }
        if (bottomsheet) {
            ModalBottomSheet(
                sheetState = expand,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                onDismissRequest = {
                    bottomsheet = false
                }
            ) {
                Box(modifier = Modifier.padding(20.dp), contentAlignment = Alignment.Center) {
                    Row {
                        var tamil by remember { mutableStateOf(false) }
                        var english by remember { mutableStateOf(false) }
                        var telugu by remember { mutableStateOf(false) }
                        var hindi by remember { mutableStateOf(false) }
                        var marathi by remember { mutableStateOf(false) }
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Spacer(Modifier.height(15.dp))
                            Text("Tamil", fontSize = 18.sp)
                            Spacer(Modifier.height(26.dp))
                            Text("English", fontSize = 18.sp)
                            Spacer(Modifier.height(26.dp))
                            Text("Hindi", fontSize = 18.sp)
                            Spacer(Modifier.height(26.dp))
                            Text("Telugu", fontSize = 18.sp)
                            Spacer(Modifier.height(26.dp))
                            Text("Marathi", fontSize = 18.sp)
                            Spacer(Modifier.height(18.dp))
                        }
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Spacer(Modifier.width(6.dp))
                                Checkbox(
                                    checked = tamil,
                                    onCheckedChange = { newstat ->
                                        tamil = newstat
                                    }
                                )
                            }
                            Row {
                                Spacer(Modifier.width(6.dp))
                                Checkbox(
                                    checked = english,
                                    onCheckedChange = { newstat ->
                                        english = newstat
                                    }
                                )
                            }
                            Row {
                                Spacer(Modifier.width(6.dp))
                                Checkbox(
                                    checked = hindi,
                                    onCheckedChange = { newstat ->
                                        hindi = newstat
                                    }
                                )
                            }
                            Row {
                                Spacer(Modifier.width(6.dp))
                                Checkbox(
                                    checked = telugu,
                                    onCheckedChange = { newstat ->
                                        telugu = newstat
                                    }
                                )
                            }
                            Row {
                                Spacer(Modifier.width(6.dp))
                                Checkbox(
                                    checked = marathi,
                                    onCheckedChange = { newstat ->
                                        marathi = newstat
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
        Box(contentAlignment = Alignment.Center) {
            ElevatedCard(
                elevation = CardDefaults.cardElevation(10.dp),
                modifier = Modifier
                    .size(width = 450.dp, height = 120.dp)
                    .padding(15.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(6.dp)
                        .clickable {}) {
                    Image(
                        painter = painterResource(id = R.drawable.redbus),
                        contentDescription = "buss"
                    )
                    Column {
                        Text("   Chennai -> Thisaiyanvillai", fontWeight = FontWeight.SemiBold)
                        Text("   17 Oct 2025 , 9:00 PM")
                        Text("   Bus - AVK Travels")
                    }
                }
            }
        }
        Row {
            Text(
                "     No Recent Issues", fontSize = 15.sp,
                color = Color.Black,
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.width(180.dp))
            Text(
                "view all", fontSize = 15.sp,
                color = Color.Blue,
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.SemiBold,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable {}
            )
        }
        Spacer(Modifier.height(15.dp))
        Row {
            Spacer(Modifier.width(115.dp))
            Image(
                painter = painterResource(id = R.drawable.file), contentDescription = "file",
                modifier = Modifier.size(width = 150.dp, height = 100.dp)
            )
        }
        Spacer(Modifier.height(15.dp))
        Row {
            Spacer(Modifier.width(135.dp))
            Text("No Recent Issues")
        }
        Spacer(Modifier.height(15.dp))
        Text(
            "     FAQ(Frequently Asked Question)",
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
        Spacer(Modifier.height(15.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            ElevatedCard(
                elevation = CardDefaults.cardElevation(10.dp),
                modifier = Modifier
                    .size(width = 450.dp, height = 100.dp)
                    .padding(15.dp)
            ) {
                Row(modifier = Modifier.clickable {}) {
                    Image(
                        painter = painterResource(id = R.drawable.redbus),
                        contentDescription = "busss",
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(Modifier.width(20.dp))
                    Column {
                        Spacer(Modifier.height(23.dp))
                        Text("               BUS FAQ", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        Row(modifier = Modifier.clickable {}) {
            ElevatedCard(
                elevation = CardDefaults.cardElevation(10.dp),
                modifier = Modifier
                    .size(width = 450.dp, height = 100.dp)
                    .padding(15.dp)
            ) {
                Row {
                    Image(
                        painter = painterResource(id = R.drawable.redtrain),
                        contentDescription = "train",
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(Modifier.width(20.dp))
                    Column {
                        Spacer(Modifier.height(23.dp))
                        Text("               TRAIN FAQ", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        Row(modifier = Modifier.clickable {}) {
            ElevatedCard(
                elevation = CardDefaults.cardElevation(10.dp),
                modifier = Modifier
                    .size(width = 450.dp, height = 100.dp)
                    .padding(15.dp)
            ) {
                Row {
                    Image(
                        painter = painterResource(id = R.drawable.redmetro),
                        contentDescription = "metro",
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(Modifier.width(20.dp))
                    Column {
                        Spacer(Modifier.height(23.dp))
                        Text("               METRO FAQ", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
        Text(
            "      Other topics",
            fontSize = 18.sp,
            color = Color.Black,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(13.dp))
        Row(modifier = Modifier.clickable {}) {
            Spacer(Modifier.width(16.dp))
            Icon(Icons.Default.EventNote, contentDescription = "note")
            Spacer(Modifier.width(46.dp))
            Text("Browze other topics", fontSize = 18.sp)
            Spacer(Modifier.width(76.dp))
            Icon(Icons.Default.ArrowForwardIos, contentDescription = "more")
        }
    }
}

@Composable
fun Bookings(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        item {
            Spacer(modifier = Modifier.height(18.dp))
        }
        item {
            Row(horizontalArrangement = Arrangement.Start) {
                var refresh by remember { mutableStateOf(false) }
                Text("My Bookings", fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.width(150.dp))
                Icon(
                    imageVector = Icons.Default.Replay,
                    contentDescription = "replay",
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { refresh = true }
                )
                if (refresh) {
                    Column {
                        CircularProgressIndicator()
                        LaunchedEffect(Unit) {
                            delay(2000)
                            refresh = false
                        }
                    }
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(15.dp))
            Box(contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(id = R.drawable.nothing),
                    contentDescription = "nothing",
                    modifier = Modifier
                        .size(300.dp)
                        .clip(CircleShape)
                )
            }
        }
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(15.dp))
                Text("You have no upcoming trips.", fontSize = 18.sp)
                Text("Plan your next journey today!!", fontSize = 18.sp)
                FilledTonalButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 60.dp, vertical = 16.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color.Black
                    ),
                    onClick = {
                        navController.navigate("book")
                    }) {
                    Text("Book", fontSize = 18.sp)
                }
                Divider(
                    modifier = Modifier.padding(12.dp),
                    color = Color.DarkGray,
                    thickness = 2.dp
                )
            }
        }
        item {
            Column {
                Text(
                    "Past Bookings",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp,
                    fontStyle = FontStyle.Italic
                )
            }
        }
        item {
            Row {
                OutlinedButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) { Text(" All ") }
                Spacer(Modifier.width(12.dp))
                OutlinedButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) { Text(" Bus ") }
                Spacer(Modifier.width(12.dp))
                OutlinedButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) { Text(" Train") }
                Spacer(Modifier.width(12.dp))
                OutlinedButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) { Text("Metro") }
            }
        }
        item {
            Column {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {},
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.redbus),
                        contentDescription = "bus",
                        modifier = Modifier.size(90.dp)
                    )
                    Spacer(modifier = Modifier.width(30.dp))
                    Column {
                        Text("Chennai - Thisaiyanvillai", fontWeight = FontWeight.SemiBold)
                        Text("26 Sep 2025, 21:40")
                        Text("Bus - Senthur Velan Travels")
                    }
                    Spacer(modifier = Modifier.width(30.dp))
                    Text("2  ", fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Person, contentDescription = "person")
                }
                Divider(modifier = Modifier.padding(9.dp), color = Color.Black)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {},
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.redbus),
                        contentDescription = "bus",
                        modifier = Modifier.size(90.dp)
                    )
                    Spacer(modifier = Modifier.width(30.dp))
                    Column {
                        Text("Thisaiyanvillai - Chennai ", fontWeight = FontWeight.SemiBold)
                        Text("6 Oct 2025, 17:10")
                        Text("Bus - TMR Travels")
                    }
                    Spacer(modifier = Modifier.width(40.dp))
                    Text("1  ", fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Person, contentDescription = "person")
                }
                Divider(modifier = Modifier.padding(9.dp), color = Color.Black)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {},
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.redtrain),
                        contentDescription = "bus",
                        modifier = Modifier.size(90.dp)
                    )
                    Spacer(modifier = Modifier.width(30.dp))
                    Column {
                        Text("Chennai - Kanniyakumari", fontWeight = FontWeight.SemiBold)
                        Text("18 Sep 2025, 17:00")
                        Text("Train - Kanniyakumari Express")
                    }
                    Spacer(modifier = Modifier.width(30.dp))
                    Text("1  ", fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Person, contentDescription = "person")
                }
                Divider(modifier = Modifier.padding(9.dp), color = Color.Black)
            }
        }
    }
}

@Composable
fun myaccount(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp), contentAlignment = Alignment.CenterStart
            ) {
                Row(modifier = Modifier.background(color = Color.Black)) {
                    Image(
                        painter = painterResource(id = R.drawable.nature),
                        contentDescription = "nature",
                        modifier = Modifier
                            .size(100.dp)
                            .fillMaxWidth()
                    )
                    Spacer(Modifier.width(40.dp))
                    Column(modifier = Modifier.background(color = Color.Black)) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "Sriraam",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 22.sp,
                            color = Color.White
                        )
                        Spacer(Modifier.height(4.dp))
                        Text("72000xxxxx", color = Color.White)
                        Spacer(Modifier.height(4.dp))
                        Text("Member since jul 2023", color = Color.White)
                    }
                    Spacer(Modifier.width(115.dp))
                }
            }
        }
        item {
            Column {
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Spacer(Modifier.height(10.dp))
                        Text("     12", fontSize = 22.sp, color = Color.Black)
                        Spacer(Modifier.height(4.dp))
                        Text("Total trips", fontSize = 18.sp, color = Color.Gray)
                    }
                    VerticalDivider(
                        thickness = 1.dp,
                        modifier = Modifier
                            .height(75.dp)
                            .padding(horizontal = 30.dp, vertical = 5.dp),
                        color = Color.Gray
                    )
                    Column {
                        Spacer(Modifier.height(10.dp))
                        Text("6246 Km", fontSize = 22.sp, color = Color.Black)
                        Spacer(Modifier.height(4.dp))
                        Text(" Travelled", fontSize = 18.sp, color = Color.Gray)
                    }
                    VerticalDivider(
                        thickness = 1.dp,
                        modifier = Modifier
                            .height(75.dp)
                            .padding(horizontal = 20.dp, vertical = 5.dp),
                        color = Color.Gray
                    )
                    Column {
                        Spacer(Modifier.height(10.dp))
                        Text("  662 Kg", fontSize = 22.sp, color = Color.Black)
                        Spacer(Modifier.height(6.dp))
                        Text("Carbon Savings", fontSize = 15.sp, color = Color.Gray)
                    }
                    VerticalDivider(
                        thickness = 1.dp,
                        modifier = Modifier
                            .height(75.dp)
                            .padding(horizontal = 35.dp, vertical = 5.dp),
                        color = Color.Gray
                    )
                }
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .padding(15.dp)
                        .clickable {},
                    elevation = CardDefaults.cardElevation(12.dp)
                ) {
                    Column {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "      RS: 50.00",
                            fontSize = 20.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(5.dp))
                        Text(
                            "       Wallet Balance",
                            fontSize = 17.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black)
                    ) {
                        Spacer(Modifier.height(7.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Black)
                        ) {
                            Spacer(Modifier.width(90.dp))
                            Text("RS: 50 expiers in 08 jan 2026", color = Color.White)
                        }
                        Spacer(Modifier.height(10.dp))
                    }
                }
                Text("    Try BlueBus in your Language", fontSize = 18.sp)
                Spacer(Modifier.height(8.dp))
                LazyRow {
                    item {
                        Spacer(Modifier.width(10.dp))
                        OutlinedButton(
                            onClick = {}, colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White, containerColor = Color.Black
                            )
                        ) {
                            Text("English")
                        }
                    }
                    item {
                        Spacer(Modifier.width(10.dp))
                        OutlinedButton(
                            onClick = {}, colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White, containerColor = Color.Black
                            )
                        ) {
                            Text(" Tamil ")
                        }
                    }
                    item {
                        Spacer(Modifier.width(10.dp))
                        OutlinedButton(
                            onClick = {}, colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White, containerColor = Color.Black
                            )
                        ) {
                            Text("Telugu")
                        }
                    }
                    item {
                        Spacer(Modifier.width(10.dp))
                        OutlinedButton(
                            onClick = {}, colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White, containerColor = Color.Black
                            )
                        ) {
                            Text(" Hindi ")
                        }
                    }
                    item {
                        Spacer(Modifier.width(10.dp))
                        OutlinedButton(
                            onClick = {}, colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White, containerColor = Color.Black
                            )
                        ) {
                            Text("Marathi")
                        }
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(7.dp))
            Row(horizontalArrangement = Arrangement.Start, modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(15.dp))
                Text("My Details", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        item {
            Spacer(
                Modifier
                    .height(20.dp)
                    .clickable {})
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.FormatLineSpacing, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Booking", fontSize = 18.sp)
                Spacer(Modifier.width(200.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.Person, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Person information", fontSize = 18.sp)
                Spacer(Modifier.width(110.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.People, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Passengers", fontSize = 18.sp)
                Spacer(Modifier.width(170.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Spacer(Modifier.height(2.dp))
            Row(horizontalArrangement = Arrangement.Start, modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(15.dp))
                Text("Payments", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        item {
            Spacer(
                Modifier
                    .height(21.dp)
                    .clickable {})
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.AccountBalanceWallet, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Your Wallet", fontSize = 18.sp)
                Spacer(Modifier.width(172.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.Note, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Payment Meathod", fontSize = 18.sp)
                Spacer(Modifier.width(115.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.UploadFile, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("GST Details", fontSize = 18.sp)
                Spacer(Modifier.width(170.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Spacer(Modifier.height(2.dp))
            Row(horizontalArrangement = Arrangement.Start, modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(15.dp))
                Text("More", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        item {
            Spacer(
                Modifier
                    .height(21.dp)
                    .clickable {})
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.Star, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Rate App", fontSize = 18.sp)
                Spacer(Modifier.width(184.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.Info, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Know About us", fontSize = 18.sp)
                Spacer(Modifier.width(136.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.Help, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Help", fontSize = 18.sp)
                Spacer(Modifier.width(221.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {}) {
                Spacer(Modifier.width(22.dp))
                Icon(imageVector = Icons.Default.ManageAccounts, contentDescription = null)
                Spacer(Modifier.width(37.dp))
                Text("Account Settings", fontSize = 18.sp)
                Spacer(Modifier.width(122.dp))
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = null)
            }
            Divider(modifier = Modifier.padding(20.dp), thickness = 1.dp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun busticketbooking(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Spacer(Modifier.height(110.dp))
        }
        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            item {

                var date by remember { mutableStateOf("") }
                var showPicker by remember { mutableStateOf(false) }

                // Initialize DatePickerState
                val calendar = Calendar.getInstance()
                val datePickerState = remember {
                    DatePickerState(
                        yearRange = 2024..2026,
                        initialSelectedDateMillis = calendar.timeInMillis,
                        locale = Locale.getDefault()
                    )
                }
                LaunchedEffect(datePickerState) {
                    snapshotFlow { datePickerState.selectedDateMillis }.collectLatest { millis ->
                        if (millis != null) {
                            date =
                                SimpleDateFormat("dd/MM", Locale.getDefault()).format(
                                    Date(
                                        millis
                                    )
                                )
                        }
                    }
                }
                if (showPicker) {
                    Dialog(onDismissRequest = { showPicker = false }) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            tonalElevation = 8.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text("Select Date", style = MaterialTheme.typography.titleMedium)
                                DatePicker(state = datePickerState)

                                Row(
                                    horizontalArrangement = Arrangement.End,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 15.dp)
                                ) {
                                    TextButton(onClick = { showPicker = false }) {
                                        Text("Cancel")
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(onClick = { showPicker = false }) {
                                        Text("OK")
                                    }
                                }
                            }
                        }
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Spacer(Modifier.width(13.dp))
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "arrow back",
                        modifier = Modifier
                            .size(25.dp)
                            .clickable { navController.navigate("home") })
                    Spacer(Modifier.width(20.dp))
                    Column {
                        Text(" Chennai -> Nagercoil", fontSize = 18.sp)
                        Text("  buses available: 3", fontSize = 13.sp, color = Color.Gray)
                    }
                    Spacer(Modifier.width(40.dp))
                    FilledTonalButton(
                        onClick = { showPicker = !showPicker },
                        colors = ButtonDefaults.buttonColors(
                            contentColor = Color.White,
                            containerColor = Color.Black
                        ), modifier = Modifier.size(width = 120.dp, height = 40.dp)
                    ) {
                        Text("Date:$date")
                    }
                }
                Divider(modifier = Modifier.padding(10.dp))
            }
            item {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    item {
                        ElevatedCard(
                            modifier = Modifier
                                .padding(12.dp)
                                .size(140.dp),
                            elevation = CardDefaults.elevatedCardElevation(
                                defaultElevation = 12.dp,
                                pressedElevation = 5.dp
                            ),
                            onClick = {}
                        ) {
                            Column(
                                modifier = Modifier
                                    .background(Color(0xFFFFC0CB))
                                    .fillMaxWidth()
                            ) {
                                Spacer(Modifier.height(15.dp))
                                Row(
                                    modifier = Modifier
                                        .background(Color(0xFFFFC0CB))
                                        .fillMaxWidth()
                                ) {
                                    Text("TRIMO", fontSize = 40.sp)
                                }
                                Spacer(Modifier.height(5.dp))
                                Row(
                                    modifier = Modifier
                                        .background(Color(0xFFFFFFFF))
                                        .fillMaxWidth()
                                ) {
                                    Text(
                                        "Rising Star on BlueBus",
                                        fontSize = 25.sp,
                                        color = Color.Black,
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                    item {
                        ElevatedCard(
                            modifier = Modifier
                                .padding(12.dp)
                                .size(140.dp),
                            elevation = CardDefaults.elevatedCardElevation(
                                defaultElevation = 12.dp,
                                pressedElevation = 5.dp
                            ),
                            onClick = {}
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFC0CB)),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Spacer(Modifier.height(50.dp))
                                Text(
                                    " Exclusive Deals ",
                                    fontSize = 19.sp
                                )
                                Text(
                                    " For Women ",
                                    fontSize = 19.sp
                                )
                                Spacer(Modifier.height(50.dp))
                            }

                        }
                    }
                    item {
                        ElevatedCard(
                            modifier = Modifier
                                .padding(12.dp)
                                .size(140.dp),
                            elevation = CardDefaults.elevatedCardElevation(
                                defaultElevation = 12.dp,
                                pressedElevation = 5.dp
                            ),
                            onClick = {}
                        ) {
                            Column(
                                modifier = Modifier
                                    .background(Color(0xFF9CE8D6))
                                    .fillMaxWidth(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Spacer(Modifier.height(50.dp))
                                Text(
                                    "  Exclusive   ",
                                    fontSize = 19.sp,
                                )
                                Text(
                                    " Deal for you ",
                                    fontSize = 19.sp,
                                )
                                Spacer(Modifier.height(50.dp))
                            }
                        }
                    }
                }
                Divider(modifier = Modifier.padding(10.dp))
            }
            item {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                )
                {
                    item {
                        val interactionSource = remember { MutableInteractionSource() }
                        val isPressed by interactionSource.collectIsPressedAsState()
                        val selctedtext = if (isPressed) Color.Black else Color.White
                        val selectedbox = if (isPressed) Color.White else Color.Black
                        OutlinedButton(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = selectedbox,
                                contentColor = selctedtext
                            ),
                            modifier = Modifier.padding(8.dp)

                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.FormatLineSpacing, contentDescription = "filter")
                                Text(" Filter & Sort")
                            }
                        }
                    }
                    item {
                        val interactionSource = remember { MutableInteractionSource() }
                        val isPressed by interactionSource.collectIsPressedAsState()
                        val selctedtext = if (isPressed) Color.Black else Color.White
                        val selectedbox = if (isPressed) Color.White else Color.Black
                        OutlinedButton(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = selectedbox,
                                contentColor = selctedtext
                            ),
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.Discount, contentDescription = "filter")
                                Text(" Deals  ")
                            }
                        }
                    }
                    item {
                        val interactionSource = remember { MutableInteractionSource() }
                        val isPressed by interactionSource.collectIsPressedAsState()
                        val selctedtext = if (isPressed) Color.Black else Color.White
                        val selectedbox = if (isPressed) Color.White else Color.Black
                        OutlinedButton(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = selectedbox,
                                contentColor = selctedtext
                            ),
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.Woman, contentDescription = "filter")
                                Text("Women Comfort")
                            }
                        }
                    }
                    item {
                        val interactionSource = remember { MutableInteractionSource() }
                        val isPressed by interactionSource.collectIsPressedAsState()
                        val selctedtext = if (isPressed) Color.Black else Color.White
                        val selectedbox = if (isPressed) Color.White else Color.Black
                        OutlinedButton(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = selectedbox,
                                contentColor = selctedtext
                            ),
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.Air, contentDescription = "filter")
                                Text("    AC   ")
                            }
                        }
                    }
                    item {
                        val interactionSource = remember { MutableInteractionSource() }
                        val isPressed by interactionSource.collectIsPressedAsState()
                        val selctedtext = if (isPressed) Color.Black else Color.White
                        val selectedbox = if (isPressed) Color.White else Color.Black
                        OutlinedButton(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = selectedbox,
                                contentColor = selctedtext
                            ),
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.Nightlight, contentDescription = "filter")
                                Text("18:00 to 22:00")
                            }
                        }
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier.background(Color.LightGray),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ElevatedCard(
                        onClick = {},
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 12.dp,
                            pressedElevation = 5.dp
                        ),
                        modifier = Modifier
                            .padding(14.dp)
                            .size(width = 450.dp, height = 205.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(25.dp)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("20:30", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Text("  -  ", fontSize = 18.sp)
                                Text("08:45", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.width(130.dp))
                                Icon(Icons.Default.CurrencyRupee, contentDescription = "rupee")
                                Text("750", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("11h 30m", fontSize = 18.sp, color = Color.Gray)
                                Text(" - ", fontSize = 18.sp)
                                Text("12 Seats", fontSize = 18.sp, color = Color.Gray)
                                Spacer(Modifier.width(80.dp))
                                Text("Onwards", fontSize = 18.sp, color = Color.Gray)
                            }
                            Spacer(Modifier.height(13.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Row {
                                        Text(
                                            "SBM Transport",
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 18.sp
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Icon(
                                            Icons.Default.DirectionsBus,
                                            contentDescription = "buss"
                                        )
                                    }
                                    Text("Non A/C Seater / Sleeper (2+1)", color = Color.DarkGray)
                                }
                                Spacer(Modifier.width(55.dp))
                                Box(
                                    contentAlignment = Alignment.Center, modifier = Modifier.clip(
                                        RoundedCornerShape(6.dp)
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .background(Color.Gray)
                                            .size(width = 60.dp, height = 50.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .background(Color.Black)
                                                .padding(3.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Spacer(Modifier.width(3.dp))
                                            Icon(
                                                Icons.Default.Star,
                                                contentDescription = "start", tint = Color.White,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Text("  4.1", color = Color.White)
                                        }
                                        Row(
                                            modifier = Modifier
                                                .padding(3.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Text("     241   ", color = Color.White)
                                        }
                                    }
                                }

                            }
                        }
                        LazyRow(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 15.dp)
                        ) {
                            item {
                                Box {
                                    Text("  11 Womens Travelling  ", fontSize = 18.sp)
                                }
                            }
                            item {
                                Spacer(Modifier.width(8.dp))
                                Box {
                                    Text("  Highly Rated by women  ", fontSize = 18.sp)
                                }
                            }

                        }
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier.background(Color.LightGray),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ElevatedCard(
                        onClick = {},
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 12.dp,
                            pressedElevation = 5.dp
                        ),
                        modifier = Modifier
                            .padding(14.dp)
                            .size(width = 450.dp, height = 205.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(25.dp)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("18:50", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Text("  -  ", fontSize = 18.sp)
                                Text("05:50", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.width(130.dp))
                                Icon(Icons.Default.CurrencyRupee, contentDescription = "rupee")
                                Text("950", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("11h 00m", fontSize = 18.sp, color = Color.Gray)
                                Text(" - ", fontSize = 18.sp)
                                Text("09 Seats", fontSize = 18.sp, color = Color.Gray)
                                Spacer(Modifier.width(80.dp))
                                Text("Onwards", fontSize = 18.sp, color = Color.Gray)
                            }
                            Spacer(Modifier.height(13.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Row {
                                        Text(
                                            "TMR Travels",
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 18.sp
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Icon(
                                            Icons.Default.DirectionsBus,
                                            contentDescription = "buss"
                                        )
                                    }
                                    Text("Non A/C Seater / Sleeper (2+1)", color = Color.DarkGray)
                                }
                                Spacer(Modifier.width(55.dp))
                                Box(
                                    contentAlignment = Alignment.Center, modifier = Modifier.clip(
                                        RoundedCornerShape(6.dp)
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .background(Color.Gray)
                                            .size(width = 60.dp, height = 50.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .background(Color.Black)
                                                .padding(3.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Spacer(Modifier.width(3.dp))
                                            Icon(
                                                Icons.Default.Star,
                                                contentDescription = "start", tint = Color.White,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Text("  4.3", color = Color.White)
                                        }
                                        Row(
                                            modifier = Modifier
                                                .padding(3.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Text("     167   ", color = Color.White)
                                        }
                                    }
                                }

                            }
                        }
                        LazyRow(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 15.dp)
                        ) {
                            item {
                                Box {
                                    Text("   Previously Booked by You  ", fontSize = 18.sp)
                                }
                            }
                            item {
                                Spacer(Modifier.width(8.dp))
                                Box {
                                    Text("  Highly Rated by women  ", fontSize = 18.sp)
                                }
                            }
                            item {
                                Spacer(Modifier.width(8.dp))
                                Box {
                                    Text("   Womens Travelling  ", fontSize = 18.sp)
                                }
                            }

                        }
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier.background(Color.LightGray),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ElevatedCard(
                        onClick = {},
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 12.dp,
                            pressedElevation = 5.dp
                        ),
                        modifier = Modifier
                            .padding(14.dp)
                            .size(width = 450.dp, height = 205.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(25.dp)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("21:35", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Text("  -  ", fontSize = 18.sp)
                                Text("08:04", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.width(130.dp))
                                Icon(Icons.Default.CurrencyRupee, contentDescription = "rupee")
                                Text("1050", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("10h 29m", fontSize = 18.sp, color = Color.Gray)
                                Text(" - ", fontSize = 18.sp)
                                Text("06 Seats", fontSize = 18.sp, color = Color.Gray)
                                Spacer(Modifier.width(80.dp))
                                Text("Onwards", fontSize = 18.sp, color = Color.Gray)
                            }
                            Spacer(Modifier.height(13.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Row {
                                        Text(
                                            "KNR Tranz",
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 18.sp
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Icon(
                                            Icons.Default.DirectionsBus,
                                            contentDescription = "buss"
                                        )
                                    }
                                    Text("A/C Sleeper (2+1)", color = Color.DarkGray)
                                }
                                Spacer(Modifier.width(125.dp))
                                Box(
                                    contentAlignment = Alignment.Center, modifier = Modifier.clip(
                                        RoundedCornerShape(6.dp)
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .background(Color.Gray)
                                            .size(width = 60.dp, height = 50.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .background(Color.Black)
                                                .padding(3.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Spacer(Modifier.width(3.dp))
                                            Icon(
                                                Icons.Default.Star,
                                                contentDescription = "start", tint = Color.White,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Text("  3.9", color = Color.White)
                                        }
                                        Row(
                                            modifier = Modifier
                                                .padding(3.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Text("     101   ", color = Color.White)
                                        }
                                    }
                                }

                            }
                        }
                        LazyRow(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 15.dp)
                        ) {
                            item {
                                Box {
                                    Text("  31 Womens Travelling  ", fontSize = 18.sp)
                                }
                            }
                            item {
                                Spacer(Modifier.width(8.dp))
                                Box {
                                    Text("  Highly Rated by women  ", fontSize = 18.sp)
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(50.dp))
            }
        }
    }
}

@Composable
fun trainbooking(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Spacer(Modifier.height(110.dp))
        }
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Spacer(Modifier.width(30.dp))
                    Icon(
                        Icons.Default.West,
                        contentDescription = "back",
                        modifier = Modifier.clickable { navController.navigate("home") })
                    Spacer(Modifier.width(20.dp))
                    Text(" Nagercoil ", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Text(" - ", fontSize = 15.sp)
                    Text(" Chennai ", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.width(85.dp))
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "edit",
                        modifier = Modifier.clickable {})
                }
                Spacer(Modifier.height(3.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Spacer(Modifier.width(80.dp))
                    Text("Thurs, 30 Oct - 2 trains", color = Color.Gray)
                }
                Divider(modifier = Modifier.padding(horizontal = 13.dp, vertical = 3.dp))
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("   O", fontWeight = FontWeight.Bold)
                        Text("   C", fontWeight = FontWeight.Bold)
                        Text("   T", fontWeight = FontWeight.Bold)
                    }
                    val date = listOf(24, 25, 26, 27, 28, 29, 30, 31, 1, 2, 3, 4, 5, 6, 7)
                    var topindex by remember { mutableIntStateOf(6) }
                    ScrollableTabRow(
                        selectedTabIndex = topindex,
                        containerColor = Color(0xFFF0F0F0),
                        indicator = { tabPositions ->
                            if (topindex < tabPositions.size) {
                                TabRowDefaults.SecondaryIndicator(
                                    modifier = Modifier.tabIndicatorOffset(tabPositions[topindex]),
                                    color = Color.Black,
                                )
                            }
                        }
                    ) {
                        date.forEachIndexed { index, title ->
                            Tab(
                                text = {
                                    Text(
                                        "$title",
                                        color = if (topindex == index) Color.DarkGray else Color.Gray
                                    )
                                },
                                selected = topindex == index,
                                onClick = { topindex = index }
                            )
                        }
                    }
                }
                Divider(modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp))
            }
            item {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(5.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(5.dp)
                    ) {
                        OutlinedButton(onClick = {}, modifier = Modifier.clip(CircleShape)) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "menu", tint = Color.Black
                            )
                        }
                    }
                    LazyRow(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(5.dp)
                    ) {
                        item {
                            OutlinedButton(onClick = {}, modifier = Modifier.padding(6.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.Person,
                                        contentDescription = "peop",
                                        tint = Color.Black
                                    )
                                    Text(" Quota", color = Color.Black)
                                    Icon(
                                        Icons.Default.KeyboardArrowDown,
                                        contentDescription = "down",
                                        tint = Color.Black
                                    )
                                }
                            }
                        }
                        item {
                            OutlinedButton(onClick = {}, modifier = Modifier.padding(6.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.Air,
                                        contentDescription = "air",
                                        tint = Color.Black
                                    )
                                    Text("  AC", color = Color.Black)
                                }
                            }
                        }
                        item {
                            OutlinedButton(onClick = {}, modifier = Modifier.padding(6.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.Train,
                                        contentDescription = "peop",
                                        tint = Color.Black
                                    )
                                    Text(" Tatkal", color = Color.Black)
                                }
                            }
                        }
                        item {
                            OutlinedButton(onClick = {}, modifier = Modifier.padding(6.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.EventSeat,
                                        contentDescription = "seat",
                                        tint = Color.Black
                                    )
                                    Text(" Class", color = Color.Black)
                                    Icon(
                                        Icons.Default.KeyboardArrowDown,
                                        contentDescription = "down",
                                        tint = Color.Black
                                    )
                                }
                            }
                        }
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Gray, shape = RoundedCornerShape(60))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(Color.White, shape = RoundedCornerShape(90))
                            .padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.CurrencyRupee, contentDescription = "paisa")
                            Column(
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            )
                            {
                                Text(" Opt for Free Cancellation", fontSize = 18.sp)
                                Text(
                                    "Instant full fare refund",
                                    fontSize = 14.sp,
                                    color = Color.Gray
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            var switch by remember { mutableStateOf(false) }
                            Switch(
                                checked = switch,
                                onCheckedChange = { newstate -> switch = newstate },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.LightGray,
                                    uncheckedThumbColor = Color.DarkGray,
                                    checkedTrackColor = Color.White,
                                    uncheckedTrackColor = Color.LightGray
                                )
                            )
                        }
                    }
                }
                Divider(modifier = Modifier.padding(13.dp))
            }
            item {
                Column(
                    modifier = Modifier
                        .background(Color.LightGray)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ElevatedCard(
                        elevation = CardDefaults.cardElevation(
                            pressedElevation = 18.dp, defaultElevation = 10.dp
                        ),
                        onClick = {},
                        modifier = Modifier
                            .size(width = 400.dp, height = 280.dp)
                            .padding(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Row(modifier = Modifier.fillMaxWidth()) {
                                Spacer(Modifier.width(16.dp))
                                Text(
                                    "12634",
                                    fontSize = 16.sp,
                                    color = Color.Blue,
                                    textDecoration = TextDecoration.Underline
                                )
                                Spacer(Modifier.width(24.dp))
                                Text("Kanyakumari Exp", fontSize = 17.sp)
                                Spacer(Modifier.width(41.dp))
                                Text("S M T W T F S")
                            }
                            Divider(modifier = Modifier.padding(12.dp))
                            Row(modifier = Modifier.fillMaxWidth()) {
                                Spacer(Modifier.width(17.dp))
                                Column {
                                    Text(
                                        text = "6:23 PM",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text("Nagercoil - Jn", color = Color.Gray)
                                }
                                Text("        -12h 12m-       ")
                                Column {
                                    Text(
                                        text = "   6:35 PM",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text("Chennai(Egmore) -Jn", color = Color.Gray)
                                }
                            }
                            Spacer(Modifier.height(10.dp))
                            LazyRow(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(10.dp))
                                                Text(" SL", fontSize = 17.sp)
                                                Spacer(Modifier.width(20.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("450", fontSize = 19.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 108", fontSize = 18.sp)
                                            }
                                        }

                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 3E", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("1050", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 75", fontSize = 18.sp)
                                            }
                                        }

                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 3A", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("1150", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 68", fontSize = 18.sp)
                                            }
                                        }

                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 2A", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("1950", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 49", fontSize = 18.sp)
                                            }
                                        }
                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 1A", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("2750", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 12", fontSize = 18.sp)
                                            }
                                        }
                                    }
                                }


                            }
                        }

                    }
                }
            }
            item {
                Column(
                    modifier = Modifier
                        .background(Color.LightGray)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ElevatedCard(
                        elevation = CardDefaults.cardElevation(
                            pressedElevation = 18.dp, defaultElevation = 10.dp
                        ),
                        onClick = {},
                        modifier = Modifier
                            .size(width = 400.dp, height = 280.dp)
                            .padding(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Row(modifier = Modifier.fillMaxWidth()) {
                                Spacer(Modifier.width(16.dp))
                                Text(
                                    "20636",
                                    fontSize = 16.sp,
                                    color = Color.Blue,
                                    textDecoration = TextDecoration.Underline
                                )
                                Spacer(Modifier.width(24.dp))
                                Text("Anantapuri Exp", fontSize = 17.sp)
                                Spacer(Modifier.width(41.dp))
                                Text("S M T W T F S")
                            }
                            Divider(modifier = Modifier.padding(12.dp))
                            Row(modifier = Modifier.fillMaxWidth()) {
                                Spacer(Modifier.width(17.dp))
                                Column {
                                    Text(
                                        text = "5:05 PM",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text("Nagercoil - Jn", color = Color.Gray)
                                }
                                Text("        -11h 05m-       ")
                                Column {
                                    Text(
                                        text = "   4:10 PM",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text("Chennai(Tamb..) -Jn", color = Color.Gray)
                                }
                            }
                            Spacer(Modifier.height(10.dp))
                            LazyRow(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(10.dp))
                                                Text(" SL", fontSize = 17.sp)
                                                Spacer(Modifier.width(20.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("430", fontSize = 19.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 73", fontSize = 18.sp)
                                            }
                                        }

                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 3E", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("1100", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 55", fontSize = 18.sp)
                                            }
                                        }

                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 3A", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("1250", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 48", fontSize = 18.sp)
                                            }
                                        }

                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 2A", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("1900", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 31", fontSize = 18.sp)
                                            }
                                        }
                                    }
                                }
                                item {
                                    ElevatedCard(
                                        modifier = Modifier
                                            .size(width = 120.dp, height = 110.dp)
                                            .padding(8.dp),
                                        onClick = {},
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 7.dp, pressedElevation = 11.dp
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .background(Color.White)
                                                .fillMaxSize()
                                        ) {
                                            Spacer(Modifier.height(17.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .background(Color.LightGray)
                                                    .fillMaxWidth()
                                            ) {
                                                Spacer(Modifier.width(6.dp))
                                                Text(" 1A", fontSize = 17.sp)
                                                Spacer(Modifier.width(14.dp))
                                                Text("₹ ", fontSize = 21.sp)
                                                Text("2725", fontSize = 18.sp)
                                            }
                                            Spacer(Modifier.height(27.dp))
                                            Row(
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("GNWL 09", fontSize = 18.sp)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(100.dp))
            }
        }
    }
}