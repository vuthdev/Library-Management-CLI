package model

import kotlinx.serialization.Serializable

@Serializable
enum class Category {
    FICTION, SCIENCE, HISTORY, TECHNOLOGY, PHILOSOPHICAL
}