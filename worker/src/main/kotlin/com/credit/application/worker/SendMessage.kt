package com.credit.application.worker

import io.camunda.client.CamundaClient
import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import org.springframework.stereotype.Component


@Component
class SendMessage(private val client: CamundaClient) {


    @JobWorker(type = "sendMessage")
    fun sendMessage(job: ActivatedJob): Map<String, Any>  {
        // PrepareMessageID
        val correlationKey = job.variablesAsMap["PrepareMessageID"]?.toString()
            ?: error("PrepareMessageID is missing")
        val message = job.variablesAsMap["preparedMessage"]?.toString()
            ?: error("PrepareMessageID is missing")
        val receiver = job.variablesAsMap["receiver"]?.toString()
            ?: error("PrepareMessageID is missing")

        client.newPublishMessageCommand()
            .messageName(receiver)
            .correlationKey(correlationKey)
            .variables(mapOf("messageID" to correlationKey,
                "message" to message))
            .send()
            .join()

        return mapOf("messageSent" to true)
    }

}