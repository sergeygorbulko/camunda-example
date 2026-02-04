package com.credit.application.worker

import io.camunda.client.annotation.JobWorker
import io.camunda.client.api.response.ActivatedJob
import io.camunda.client.CamundaClient
import org.springframework.stereotype.Component
import kotlin.random.Random


fun checkOrderId(job: ActivatedJob): String {
    val orderId = job.variablesAsMap["orderId"]?.toString()
        ?: error("orderId is missing in variables")
    return orderId
}

@Component
class Order(private val camundaClient: CamundaClient) {
    @JobWorker(type = "collectMoney")
    public fun collectMoney(job: ActivatedJob): Map<String, Any> {
        val orderId = checkOrderId(job)

        val mustCancel = Random.nextBoolean()

        if (mustCancel) {
            camundaClient
                .newPublishMessageCommand()
                .messageName("AddMoneyMessage")
                .correlationKey(orderId)
                .variables(mapOf("AddMoneyMessage" to "need to add some money"))
                .send()
                .join()
        }

        return mapOf("paymentCollected" to !mustCancel)
    }

    @JobWorker(type = "fetchItems")
    public fun fetchItems(job: ActivatedJob): Map<String, Any> {
        val orderId = checkOrderId(job)

        val mustCancel = Random.nextBoolean()
        val moneyEnough = job.variablesAsMap["moneyEnough"]?.toString()?.toBoolean() ?: false

        if (mustCancel && !moneyEnough) {
            camundaClient
                .newPublishMessageCommand()
                .messageName("CancelOrder")
                .correlationKey(orderId)
                .variables(mapOf("cancelReason" to "fetch_items_failed"))
                .send()
                .join()
        }

        return mapOf("itemsCollected" to !mustCancel,
            "moneyEnough" to moneyEnough)
    }

    @JobWorker(type = "shipOrder")
    public fun shipOrder(job: ActivatedJob): Map<String, Any> {
        return mapOf("orderShipped" to Random.nextBoolean())
    }

    @JobWorker(type = "addMoney")
    fun addMoney(job: ActivatedJob): Map<String, Any> {
        return mapOf("moneyEnough" to Random.nextBoolean())
    }

}