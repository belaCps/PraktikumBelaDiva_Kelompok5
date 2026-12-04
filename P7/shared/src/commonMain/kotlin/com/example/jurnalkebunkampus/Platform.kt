package com.example.jurnalkebunkampus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
