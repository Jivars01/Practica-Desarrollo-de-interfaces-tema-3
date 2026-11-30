package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.example.project.domain.models.repository.usecase.ScheduleDay
import org.example.project.domain.models.repository.usecase.SportsCategory
import org.example.project.domain.models.repository.usecase.SportsEvent
import org.example.project.presentation.states.ScheduleUiState

class ScheduleViewModel(
    initialDays: List<ScheduleDay>
): ViewModel() {

    private val _uiState = MutableStateFlow(ScheduleUiState())
    val uiState: StateFlow<ScheduleUiState> = _uiState.asStateFlow()

    init{
        _uiState.update {
            it.copy(
                days = initialDays,
                selectedDayId = initialDays.firstOrNull()?.id.orEmpty()
            )
        }
    }

    fun onDaySelected(dayId: String) =
        _uiState.update { it.copy(selectedDayId = dayId) }

    fun onCategorySelected(category: SportsCategory) =
        _uiState.update { it.copy(selectedCategory = category, isFilterMenuExpanded = false) }

    fun onFilterMenuToggle() =
        _uiState.update { it.copy(isFilterMenuExpanded = !it.isFilterMenuExpanded) }

    fun onEventSelected(event: SportsEvent?) =
        _uiState.update { it.copy(selectedEvent = event) }

}