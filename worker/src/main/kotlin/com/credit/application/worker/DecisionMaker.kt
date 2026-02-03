package com.credit.application.worker

import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import org.springframework.stereotype.Component
import kotlin.random.Random

@Component
open class DecisionMaker {

    @JobWorker
    public fun decision(job: ActivatedJob): Map<String, Boolean> {
        return mapOf("decision" to Random.nextBoolean())
    }
}