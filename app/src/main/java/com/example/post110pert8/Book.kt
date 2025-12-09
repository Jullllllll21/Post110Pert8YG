package com.example.post110pert8

data class Book(
    var id: String? = null,
    val title: String? = null,
    val description: String? = null,
    val releaseDate: String? = null,
    var isCompleted: Boolean = false
)