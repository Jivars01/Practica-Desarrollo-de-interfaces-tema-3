package org.example.project.presentation.states

import org.example.project.domain.models.repository.usecase.ScheduleDay
import org.example.project.domain.models.repository.usecase.SportsCategory
import org.example.project.domain.models.repository.usecase.SportsEvent

data class ScheduleUiState (
    val days: List<ScheduleDay> = emptyList(),
    val selectedDayId : String = "",
    val selectedCategory: SportsCategory = SportsCategory.ALL,
    val isFilterMenuExpanded: Boolean = false,
    val selectedEvent: SportsEvent? = null
) {
    val currentDay: ScheduleDay?
        get() = days.find { it.id == selectedDayId } ?: days.firstOrNull()

    val filteredEventsForSelectedDay: List<SportsEvent>
        get() {
            val events = currentDay?.events.orEmpty()
            return if (selectedCategory == SportsCategory.ALL) {
                events
            } else {
                events.filter { it.category == selectedCategory }
            }
        }
}