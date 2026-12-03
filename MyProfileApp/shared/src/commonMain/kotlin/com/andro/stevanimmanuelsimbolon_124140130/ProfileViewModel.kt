package com.andro.stevanimmanuelsimbolon_124140130

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun toggleFollow() = _uiState.update { it.copy(isFollowing = !it.isFollowing) }

    fun toggleDarkMode() = _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }

    fun mulaiEdit() = _uiState.update {
        it.copy(isEditing = true, draftName = it.name, draftBio = it.bio)
    }

    fun ubahDraftName(value: String) = _uiState.update { it.copy(draftName = value) }

    fun ubahDraftBio(value: String) = _uiState.update { it.copy(draftBio = value) }

    fun simpanProfil() = _uiState.update {
        it.copy(
            name = it.draftName.trim().ifEmpty { it.name },
            bio = it.draftBio.trim().ifEmpty { it.bio },
            isEditing = false
        )
    }

    fun batalEdit() = _uiState.update { it.copy(isEditing = false) }
}
