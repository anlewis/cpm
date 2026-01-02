package com.anarkblad.cpm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform