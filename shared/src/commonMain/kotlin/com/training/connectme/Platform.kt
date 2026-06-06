package com.training.connectme

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform