        package com.example.manaclestudent
        sealed class routes(val route: String) {

            object Splash: routes("SplashScreen")
            object Login:routes("LoginScreen")
            object DashBoard:routes("DashBoard")
            object DashBoard1:routes("DashBoard1")
            object DashBoard2:routes("DashBoard2")
            object teacherdashboard:routes("teacherdashboard")
            object HomeWork:routes("HomeWork")
            object HomeWorkDetails : routes("HomeWorkDetails/{id}")
            object Leave : routes("Leave")
            object LeaveApply : routes("LeaveApply")
            object TimeTable : routes("TimeTable")
            object TeachersTimeTable : routes("TeachersTimeTable")
            object Profile : routes("profile")

            object gallery: routes("gallery")
            object photos: routes("photos/{encodedImages}")

            object preview: routes("preview/{encodedPhoto}")
            object Curiculam: routes("Curiculam")
            object CuriculamDetails: routes("CuriculamDetails/{title}/{time}/{date}/{description}/{file}")

           object birthday : routes("Birthday")
           object Attendance : routes("Attendance")
           object Calender : routes("Calender")
           object Notification : routes("Notification")
           object Performance : routes("Performance")
           object AccountSwitch : routes("AccountSwitchScreen")



        }