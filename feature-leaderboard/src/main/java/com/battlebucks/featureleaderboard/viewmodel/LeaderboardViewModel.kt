package com.battlebucks.featureleaderboard.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.battlebucks.domain.usecase.ObserveLeaderboardUseCase
import com.battlebucks.domain.usecase.StartLeaderboardUseCase
import com.battlebucks.featureleaderboard.state.LeaderboardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LeaderboardViewModel @Inject constructor(
    observeLeaderboard: ObserveLeaderboardUseCase,
    private val startLeaderboard: StartLeaderboardUseCase
) : ViewModel() {

    val uiState =
        observeLeaderboard()
            .map {
                LeaderboardUiState(
                    players = it.players
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = LeaderboardUiState()
            )

    init {
        viewModelScope.launch {
            startLeaderboard()
        }
    }
}