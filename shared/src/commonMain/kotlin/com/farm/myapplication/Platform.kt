package com.farm.myapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform