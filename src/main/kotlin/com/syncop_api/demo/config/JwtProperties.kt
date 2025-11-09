package com.syncop_api.demo.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "jwt")
data class JwtProperties(
    var secret: String = "your-secret-key-change-this-in-production-use-a-long-random-string",
    var expiration: Long = 86400000 // 24 hours in milliseconds
)

