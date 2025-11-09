package com.syncop_api.demo.entity

import jakarta.persistence.*

@Entity
@Table(name = "transaction_status")
data class TransactionStatus(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,

    @Column(name = "status_code", nullable = false, unique = true, length = 20)
    val statusCode: String,

    @Column(name = "status_name", nullable = false, length = 50)
    val statusName: String,

    val description: String? = null
)

