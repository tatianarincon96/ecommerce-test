package com.example

import com.rabbitmq.client.*

fun main() {
    println("Iniciando Servicio de Notificaciones (Ktor)...")

    // Configuración de RabbitMQ
    val EXCHANGE_NAME = "orders-exchange"
    val QUEUE_NAME = "notification_queue"
    val ROUTING_KEY = "order.shipped"

    val factory = ConnectionFactory()
    factory.host = "localhost" // Desde Docker
    val connection = factory.newConnection()
    val channel = connection.createChannel()

    // Declara el Exchange (debe coincidir con el publicador)
    channel.exchangeDeclare(EXCHANGE_NAME, "topic", true)

    // Declara la cola
    channel.queueDeclare(QUEUE_NAME, true, false, false, null)

    // Vincula la cola al exchange con el routing key específico
    channel.queueBind(QUEUE_NAME, EXCHANGE_NAME, ROUTING_KEY)

    println(" [*] Esperando mensajes con routing key '$ROUTING_KEY'...")

    // Define el consumidor
    val consumer = object : DefaultConsumer(channel) {
        override fun handleDelivery(
            consumerTag: String,
            envelope: Envelope,
            properties: AMQP.BasicProperties,
            body: ByteArray
        ) {
            val message = String(body, Charsets.UTF_8)
            println(" [x] Recibido: '$message'")
            println(" ----> ¡¡EMAIL SIMULADO!! Enviando email por pedido enviado.")

            // Confirma que el mensaje fue procesado
            channel.basicAck(envelope.deliveryTag, false)
        }
    }

    // Inicia el consumo
    channel.basicConsume(QUEUE_NAME, false, consumer) // 'false' para ack manual
}