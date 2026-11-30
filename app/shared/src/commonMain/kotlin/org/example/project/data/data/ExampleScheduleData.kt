package org.example.project.data.data

import org.example.project.domain.models.repository.usecase.DayOfWeekKey
import org.example.project.domain.models.repository.usecase.ScheduleDay
import org.example.project.domain.models.repository.usecase.SportsCategory
import org.example.project.domain.models.repository.usecase.SportsEvent

object ExampleScheduleData {

    val weeklySchedule: List<ScheduleDay> = listOf(
        ScheduleDay(
            id = "day_1",
            dayKey = DayOfWeekKey.MONDAY,
            dayNumber = 30,
            events = listOf(
                SportsEvent(
                    id = "evt_1",
                    title = "Nombre Evento Deportivo",
                    time = "17:00",
                    category = SportsCategory.FOOTBALL,
                    homeTeam = "Equipo A",
                    awayTeam = "Equipo B",
                    isFavorite = true
                ),
                SportsEvent(
                    id = "evt_2",
                    title = "Nombre Evento Deportivo",
                    time = "19:30",
                    category = SportsCategory.BASKETBALL,
                    homeTeam = "Equipo C",
                    awayTeam = "Equipo D"
                )
            )
        ),
        ScheduleDay(
            id = "day_2",
            dayKey = DayOfWeekKey.TUESDAY,
            dayNumber = 1,
            events = listOf(
                SportsEvent(
                    id = "evt_3",
                    title = "Nombre Evento Deportivo",
                    time = "18:00",
                    category = SportsCategory.RUGBY,
                    homeTeam = "Equipo E",
                    awayTeam = "Equipo F"
                ),
                SportsEvent(
                    id = "evt_4",
                    title = "Nombre Evento Deportivo",
                    time = "21:00",
                    category = SportsCategory.FOOTBALL,
                    homeTeam = "Equipo G",
                    awayTeam = "Equipo H"
                )
            )
        ),
        ScheduleDay(
            id = "day_3",
            dayKey = DayOfWeekKey.WEDNESDAY,
            dayNumber = 2,
            events = emptyList()
        )
    )
}