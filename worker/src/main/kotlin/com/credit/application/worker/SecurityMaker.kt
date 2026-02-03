package com.credit.application.worker

import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import org.springframework.stereotype.Component
import kotlin.random.Random
import kotlin.random.nextInt

@Component
open class SecurityMaker {

    @JobWorker
    public fun inside(job: ActivatedJob): Map<String, Boolean> {
        return mapOf("insideRisk" to Random.nextBoolean())
    }

    @JobWorker
    public fun outside(job: ActivatedJob): Map<String, Boolean> {
        return mapOf("outsiceRisk" to Random.nextBoolean())
    }

    @JobWorker
    public fun info(job: ActivatedJob): Map<String, Int> {
        return mapOf("passport" to Random.nextInt(100_000, 1_000_000))
    }
}
