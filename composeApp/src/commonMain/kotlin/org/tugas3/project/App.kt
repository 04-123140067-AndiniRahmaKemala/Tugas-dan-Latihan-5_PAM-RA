package org.tugas3.project

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.tugas3.project.data.Note
import org.tugas3.project.ui.*
import org.tugas3.project.viewmodel.NotesViewModel
import org.tugas3.project.viewmodel.ProfileViewModel

@Composable
fun App(
    profileViewModel: ProfileViewModel = viewModel { ProfileViewModel() },
    notesViewModel: NotesViewModel = viewModel { NotesViewModel() }
) {
    val profileUiState by profileViewModel.uiState.collectAsState()
    val notes by notesViewModel.notes.collectAsState()
    
    val darkTheme = profileUiState.isDarkMode || isSystemInDarkTheme()

    val cuteLightTheme = lightColorScheme(
        primary = Color(0xFFE91E63),
        secondary = Color(0xFF9C27B0),
        tertiary = Color(0xFFFFB74D),
        background = Color(0xFFFFF0F5),
        surface = Color.White,
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFD1DC)
    )

    val cuteDarkTheme = darkColorScheme(
        primary = Color(0xFFFF80AB),
        secondary = Color(0xFFCE93D8),
        background = Color(0xFF1A1A1A)
    )

    MaterialTheme(
        colorScheme = if (darkTheme) cuteDarkTheme else cuteLightTheme,
        typography = Typography()
    ) {
        MainScreen(
            notes = notes,
            notesViewModel = notesViewModel,
            profileViewModel = profileViewModel
        )
    }
}

@Composable
fun MainScreen(
    notes: List<Note>,
    notesViewModel: NotesViewModel,
    profileViewModel: ProfileViewModel
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val profileUiState by profileViewModel.uiState.collectAsState()
    var isEditingProfile by remember { mutableStateOf(false) }

    val bottomNavItems = listOf(
        BottomNavItem.Notes,
        BottomNavItem.Favorites,
        BottomNavItem.Profile
    )

    val showBottomBar = bottomNavItems.any { it.route == currentDestination?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        NavigationBarItem(
                            icon = { 
                                Icon(
                                    item.icon,
                                    contentDescription = item.label 
                                ) 
                            },
                            label = { Text(item.label, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Notes.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(BottomNavItem.Notes.route) {
                NotesScreen(
                    notes = notes,
                    onNoteClick = { id -> navController.navigate(Screen.NoteDetail.createRoute(id)) },
                    onAddNoteClick = { navController.navigate(Screen.AddNote.route) },
                    onToggleFavorite = { id -> notesViewModel.toggleFavorite(id) }
                )
            }
            
            composable(BottomNavItem.Favorites.route) {
                FavoritesScreen(
                    notes = notes,
                    onNoteClick = { id -> navController.navigate(Screen.NoteDetail.createRoute(id)) },
                    onToggleFavorite = { id -> notesViewModel.toggleFavorite(id) }
                )
            }
            
            composable(BottomNavItem.Profile.route) {
                if (isEditingProfile) {
                    EditProfileScreen(
                        uiState = profileUiState,
                        onSave = { name, bio, photoDeleted ->
                            profileViewModel.updateName(name)
                            profileViewModel.updateBio(bio)
                            if (photoDeleted) {
                                profileViewModel.updateProfileImage("deleted")
                            }
                            isEditingProfile = false
                        },
                        onCancel = { isEditingProfile = false },
                        onDarkModeToggle = { profileViewModel.toggleDarkMode(it) }
                    )
                } else {
                    ProfileScreen(
                        uiState = profileUiState,
                        onEditClick = { isEditingProfile = true }
                    )
                }
            }

            composable(
                route = Screen.NoteDetail.route,
                arguments = listOf(navArgument("noteId") { type = NavType.IntType })
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
                val note = notes.find { it.id == noteId }
                NoteDetailScreen(
                    note = note,
                    onBack = { navController.popBackStack() },
                    onEdit = { id -> navController.navigate(Screen.EditNote.createRoute(id)) },
                    onDelete = { id -> 
                        notesViewModel.deleteNote(id)
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.AddNote.route) {
                AddEditNoteScreen(
                    onSave = { title, content, category ->
                        notesViewModel.addNote(title, content, category)
                        navController.popBackStack()
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.EditNote.route,
                arguments = listOf(navArgument("noteId") { type = NavType.IntType })
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
                val note = notes.find { it.id == noteId }
                AddEditNoteScreen(
                    note = note,
                    onSave = { title, content, category ->
                        notesViewModel.updateNote(noteId, title, content, category)
                        navController.popBackStack()
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
