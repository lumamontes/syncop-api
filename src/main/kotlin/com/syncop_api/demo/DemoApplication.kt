package com.syncop_api.demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.syncop_api.demo"])
class SyncopApiApplication

fun main(args: Array<String>) {
	runApplication<SyncopApiApplication>(*args)
}
