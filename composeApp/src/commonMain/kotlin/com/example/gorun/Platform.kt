package com.example.gorun

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform