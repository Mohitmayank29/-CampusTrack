package com.example.manaclestudent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.manaclestudent.TimeTable.TeachersTimeTableScreen
import com.example.manaclestudent.TimeTable.TimeTableScreen
import com.example.manaclestudent.gallery.GalleryScreen
import com.example.manaclestudent.gallery.PhotosScreen
import com.example.manaclestudent.gallery.PreviewScreen
import com.example.manaclestudent.ui.screens.HomeWorkDetailScreen
import com.example.manaclestudent.ui.theme.ManaclestudentTheme


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ManaclestudentTheme {
                val navController = rememberNavController()
//                BirthdayScreen(navController)
//                PerformanceScreen(navController)
//                AttendanceScreen(navController)
//                NotificationScreen(navController)
//                CalendarScreen(navController)
//                GalleryScreen(navController)
//                AccountSwitchScreen(navController)
//                ProfileScreen(navController)
                Appnavigation()

            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Appnavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = routes.Splash.route) {

        composable(routes.Splash.route) { SplashScreen(navController) }
        composable(routes.Login.route) { LoginScreen(navController) }
//        composable(routes.DashBoard.route) { DashBoardScreen(navController) }
//        composable(routes.DashBoard1.route) { DashBoardScreen1(navController) }
        composable(routes.DashBoard2.route) { DashBoardScreen2(navController) }
        composable(routes.HomeWork.route) { HomeworkScreen(navController) }
        composable(routes.HomeWorkDetails.route) { HomeWorkDetailScreen(navController) }
        composable(routes.Leave.route) { LeaveScreen(navController) }
        composable(routes.LeaveApply.route) { LeaveApplyScreen(navController) }
        composable(routes.TimeTable.route) { TimeTableScreen(navController) }
        composable(routes.TeachersTimeTable.route) { TeachersTimeTableScreen(navController) }
        composable(routes.gallery.route) { GalleryScreen(navController) }
        composable(
            route = routes.photos.route + "/{encodedImages}",
            arguments = listOf(navArgument("encodedImages") { type = NavType.StringType })
        ) {
            val encodedImages = it.arguments?.getString("encodedImages") ?: ""
            PhotosScreen(navController, encodedImages)
        }
        composable(
            route = routes.preview.route + "/{encodedPhoto}",
            arguments = listOf(navArgument("encodedPhoto") { type = NavType.StringType })
        ) {
            val encodedPhoto = it.arguments?.getString("encodedPhoto") ?: ""
            PreviewScreen(navController, encodedPhoto)
        }
        composable(routes.Curiculam.route){CurricularScreen(navController)}
        composable(
            route = routes.CuriculamDetails.route +"/{title}"+"/{time}"+ "/{date}" + "/{description}" +"/{file}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("time") { type = NavType.StringType },
                navArgument("date") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType },
                navArgument("file") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val args = backStackEntry.arguments!!
            val item = CuricularData(
                title = args.getString("title") ?: "",
                time = args.getString("time") ?: "",
                date = args.getString("date") ?: "",
                description = args.getString("description") ?: "",
                file = args.getString("file") ?: ""
            )
            CuriculamDetailsScreen(item,navController)
        }
        composable(routes.Notification.route) {NotificationScreen(navController)  }
        composable(routes.Profile.route) {ProfileScreen(navController)  }
        composable(routes.birthday.route) {BirthdayScreen(navController)  }
        composable(routes.Calender.route) {CalendarScreen(navController)  }
        composable(routes.gallery.route) {GalleryScreen(navController)  }
        composable(routes.Attendance.route) {AttendanceScreen(navController)  }
        composable(routes.Performance.route) {PerformanceScreen(navController)  }
        composable(routes.AccountSwitch.route) {AccountSwitchScreen(navController)  }
        composable(routes.teacherdashboard.route) {StaffDashboardScreen(navController)  }
        composable(routes.TeachersTimeTable.route) {TeachersTimeTableScreen(navController)  }
    }
}