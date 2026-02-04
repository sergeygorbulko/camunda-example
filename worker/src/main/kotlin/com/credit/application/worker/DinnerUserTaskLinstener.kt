package com.credit.application.worker


import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import org.springframework.stereotype.Component

@Component
open class DinnerUserTask {

    @JobWorker(type = "dinner.decide.creating")
    fun onCreating(job: ActivatedJob) {
        println("DinnerDecide: creating. key=${job.key}")
        // тут можно валидировать переменные, проставить дефолты и т.д.
        // Если нужно записать переменные в процесс — верни Map или используй complete с variables
    }

    @JobWorker(type = "dinner.decide.assigning")
    fun onAssigning(job: ActivatedJob) {
        println("DinnerDecide: assigning. key=${job.key}")
    }

    @JobWorker(type = "dinner.decide.updating")
    fun onUpdating(job: ActivatedJob) {
        println("DinnerDecide: updating. key=${job.key}")
    }

    @JobWorker(type = "dinner.decide.completing")
    fun onCompleting(job: ActivatedJob) {
        println("DinnerDecide: completing. key=${job.key}")
    }

    @JobWorker(type = "dinner.decide.canceling")
    fun onCanceling(job: ActivatedJob) {
        println("DinnerDecide: canceling. key=${job.key}")
    }
}