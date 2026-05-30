package com.example.manaclestudent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeworkScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val tabs = listOf("Date Wise", "Subject Wise")

    val allHomework = listOf(
            HomeworkItem(
                id = 1,
                subject = "Mathematics",
                type = "Assignment",
                date = "2025-11-01",
                title = "Algebra Equations Practice",
                description = "Solve the given set of 20 algebraic equations covering linear and quadratic forms.",
                Teachername = "Mr. Sharma",
                fileUrl = "https://example.com/homework/math1.pdf",
                status = "Pending"
            ),
    HomeworkItem(
        id = 2,
        subject = "English",
        type = "Essay",
        date = "2025-11-02",
        title = "Essay on Climate Change",
        description = "Write an essay in about 500 words discussing the effects of climate change on agriculture.",
        Teachername = "Ms. Priya Mehta",
        fileUrl = "https://example.com/homework/english1.pdf",
        status = "Submitted"
    ),
    HomeworkItem(
        id = 3,
        subject = "Science",
        type = "Project",
        date = "2025-11-03",
        title = "Solar System Model",
        description = "Create a 3D model of the solar system using waste materials and label all planets.",
        Teachername = "Mr. Rajesh Kumar",
        fileUrl = "https://example.com/homework/science1.pdf",
        status = "Pending"
    ),
    HomeworkItem(
        id = 4,
        subject = "History",
        type = "Worksheet",
        date = "2025-11-04",
        title = "Mughal Empire Timeline",
        description = "Fill in the worksheet with key events during Akbar’s reign using class notes and references.",
        Teachername = "Ms. Neha Singh",
        fileUrl = "https://example.com/homework/history1.pdf",
        status = "Checked"
    ),
    HomeworkItem(
        id = 5,
        subject = "Computer Science",
        type = "Coding Task",
        date = "2025-11-05",
        title = "Kotlin Basics Practice",
        description = "Write 5 Kotlin programs demonstrating loops, conditions, and functions.",
        Teachername = "Mr. Anil Verma",
        fileUrl = "https://example.com/homework/cs1.pdf",
        status = "Submitted"
    ),    HomeworkItem(
            id = 6,
            subject = "Computer Science",
            type = "Coding Task",
            date = "2025-11-05",
            title = "Kotlin Basics Practice",
            description = "Write 5 Kotlin programs demonstrating loops, conditions, and functions.",
            Teachername = "Mr. Anil Verma",
            fileUrl = "https://example.com/homework/cs1.pdf",
            status = "Submitted"
        )
    )




    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .background(Color.White)
            .imePadding()
    ) {
        Column {
            CommonTopBar(
                title = "HomeWork",
                onBackClick = { navController.popBackStack() }
            )

            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                contentColor = Color.Blue,
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        Modifier
                            .tabIndicatorOffset(tabPositions[selectedTab])
                            .height(3.dp)
                            .background(Color.Blue)
                    )
                }

            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        selectedContentColor = Color.Blue,
                        text = {
                            Text(
                                title,
                                color = if (selectedTab == index) Color.Blue else Color.Gray,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }

            when (selectedTab) {
                0 -> DateWiseView(allHomework,navController)
                1 -> SubjectWiseView(allHomework,navController)
            }
        }
    }
}

@Composable
fun DateWiseView(allHomework: List<HomeworkItem>,navController: NavController) {
    val groupedByDate = allHomework.groupBy { it.date }

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        groupedByDate.forEach { (date, list) ->
            item {
                ExpandableDateWise(date,list,navController)
            }
//            item {
//                Text(
//                    text = date,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .background(Color(0xFFF2F2F2))
//                        .padding(10.dp),
//                    fontWeight = FontWeight.Bold,
//                    color = Color.Black
//                )
//            }
//
//            items(list) { item ->
//                HomeworkCard(item)
//            }
        }
    }
}

@Composable
fun SubjectWiseView(allHomework: List<HomeworkItem>,navController: NavController) {
    val groupedBySubject = allHomework.groupBy { it.subject }
    val subjectsWithAll = listOf("All Subjects" to allHomework) + groupedBySubject.toList()

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        subjectsWithAll.forEach { (subject, items) ->
            item {
                ExpandableSubject(
                    subject, items,navController)
            }
        }
    }
}

@Composable
fun ExpandableSubject(subjectName: String , items: List<HomeworkItem>,navController: NavController) {
    var expanded by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .clickable( interactionSource = interactionSource,
                indication = null )  { expanded = !expanded }
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = subjectName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E64C8),
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = Color.Gray
            )
        }

        AnimatedVisibility(visible = expanded) {
            Column {
                Spacer(modifier = Modifier.height(8.dp))
                items.forEach { HomeworkCard(it,
                    onClick = {
                    navController.navigate(routes.HomeWorkDetails.route)
                    }) }
            }
        }
    }
}
@Composable
fun ExpandableDateWise(Date: String, items: List<HomeworkItem>,navController: NavController) {
    var expanded by remember { mutableStateOf(true) }
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .background(Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
            .clickable( interactionSource = interactionSource,
                indication = null )  { expanded = !expanded }
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text =Date,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E64C8),
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = Color.Gray
            )
        }

        AnimatedVisibility(visible = expanded) {
            Column {
                Spacer(modifier = Modifier.height(8.dp))
                items.forEach { HomeworkCard(it
                , onClick = {

                        navController.navigate(routes.HomeWorkDetails.route)


                    }) }
            }
        }
    }
}
@Composable
fun HomeworkCard(item: HomeworkItem,onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{
                    onClick
            }
            .padding( vertical = 6.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE9F1FF))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = item.subject, fontWeight = FontWeight.Bold, color = Color.Blue)
            Text(text = item.type, color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = item.title, fontWeight = FontWeight.SemiBold, color = Color.Black)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = item.description, fontSize = 13.sp, color = Color.DarkGray)
        }
    }
}

data class HomeworkItem(
    val id: Int,
    val subject: String,
    val type: String,
    val date: String,
    val title: String,
    val description: String,
    val Teachername:String,
    val fileUrl: String,
    val status: String
)

@Preview
@Composable
private fun PreviewHomeWorkScreen() {
    HomeworkScreen(rememberNavController())
}
