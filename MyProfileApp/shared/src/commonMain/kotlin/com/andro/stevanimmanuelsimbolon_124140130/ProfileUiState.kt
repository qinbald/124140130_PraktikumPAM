package com.andro.stevanimmanuelsimbolon_124140130

data class ProfileUiState(
    val name: String = "Stevan Immanuel Simbolon",
    val bio: String = "WEB Developer",
    val email: String = "stevan.124140130@student.itera.ac.id",
    val phone: String = "082120908009",
    val location: String = "lampung selatan, sumatera",
    val isFollowing: Boolean = false,
    val isDarkMode: Boolean = false,
    val isEditing: Boolean = false,
    val draftName: String = name,
    val draftBio: String = bio
)
