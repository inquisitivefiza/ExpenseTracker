package com.example.expensetracker.presentation.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.expensetracker.presentation.addedit.AddEditExpenseScreen
import com.example.expensetracker.presentation.list.ExpenseListScreen

object Routes {
    const val LIST = "list"
    const val ADD_EDIT = "add_edit?expenseId={expenseId}"
    fun addEdit(id: Long = -1L) = "add_edit?expenseId=$id"
}

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            ExpenseListScreen(
                onAdd = { nav.navigate(Routes.addEdit()) },
                onEdit = { id -> nav.navigate(Routes.addEdit(id)) }
            )
        }
        composable(
            route = Routes.ADD_EDIT,
            arguments = listOf(navArgument("expenseId") {
                type = NavType.LongType
                defaultValue = -1L
            })
        ) {
            AddEditExpenseScreen(onDone = { nav.popBackStack() })
        }
    }
}
