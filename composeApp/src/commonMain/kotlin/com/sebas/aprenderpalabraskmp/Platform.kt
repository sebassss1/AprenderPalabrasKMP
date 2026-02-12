package com.sebas.aprenderpalabraskmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform