package org.example.project.domain.models.repository.usecase

data class ScheduleDay(
    val id: String,
    val dayKey: DayOfWeekKey,
    val dayNumber: Int,
    val events: List<SportsEvent>
)