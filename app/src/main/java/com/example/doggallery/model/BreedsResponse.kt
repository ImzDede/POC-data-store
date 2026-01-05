package com.example.doggallery.model

data class BreedsResponse(
    val message: Map<String, List<String>>,
    val status: String
)
