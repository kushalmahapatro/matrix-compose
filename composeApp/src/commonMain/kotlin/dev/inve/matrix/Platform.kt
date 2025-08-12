package dev.inve.matrix

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform