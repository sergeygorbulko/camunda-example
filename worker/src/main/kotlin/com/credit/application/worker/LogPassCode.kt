package com.credit.application.worker

import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import io.camunda.client.CamundaClient
import org.springframework.stereotype.Component
import kotlin.random.Random

@Component
class LogPassCode {

    @JobWorker(type = "checkLoginAndPassword")
    fun checkLoginAndPassword(job: ActivatedJob): Map<String, Boolean>{
        val login = job.variablesAsMap["login"]?.toString() ?: error("login is missing in variables")
        val password = job.variablesAsMap["password"]?.toString() ?: error("password is missing in variables")

        if (login == "demo" && password == "demo") {
            return mapOf("checkLogAndPass" to true)
        } else {
            return mapOf("checkLogAndPass" to false)
        }
    }

    @JobWorker(type = "generateCode")
    fun generateCode(job: ActivatedJob): Map<String, Int>{
        return mapOf("codeGenerated" to Random.nextInt(1000, 9999))
    }

    @JobWorker(type = "sendCode")
    fun sendCode(job: ActivatedJob): Map<String, Int>{
        val codeG = job.variablesAsMap["codeGenerated"]?.toString()?.toIntOrNull() ?: error("Code must be generated")
        return mapOf("code" to codeG)
    }

    @JobWorker(type = "checkCode")
    fun checkCode(job: ActivatedJob): Map<String, Boolean>{
        val codeFromForm = job.variablesAsMap["codeFromForm"]?.toString()?.toIntOrNull() ?: error("code is missing or invalid in variables")
        val code = job.variablesAsMap["code"]?.toString()?.toIntOrNull() ?: error("code is missing or invalid in variables")

        return mapOf("codeValid" to (codeFromForm == code))
    }
}