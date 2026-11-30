package org.example.project.domain.models.repository.usecase

data class SportsEvent(
    val id: String,
    val title : String,
    val time : String,
    val category: SportsCategory,
    val homeTeam : String,
    val awayTeam : String,
    val isFavorite : Boolean = false
) {
}