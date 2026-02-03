package com.credit.application.worker

import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import org.springframework.stereotype.Component
import kotlin.random.Random

@Component
class ServiceMaker {
    @JobWorker
    public fun partnerSystem(job: ActivatedJob): Map<String, Boolean> {
        return mapOf("relaible" to Random.nextBoolean())
    }
    @JobWorker
    public fun publicSystem(job: ActivatedJob): Map<String, Boolean> {
        return mapOf("hasCredit" to Random.nextBoolean())
    }
    @JobWorker
    public fun coreBanking(job: ActivatedJob): Map<String, Int> {
        return mapOf("countCredit" to Random.nextInt(10))
    }
    @JobWorker
    public fun aml(job: ActivatedJob): Map<String, Boolean> {
        return mapOf("blackList" to Random.nextBoolean())
    }
}