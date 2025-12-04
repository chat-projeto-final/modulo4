package com.kaykys.producer.event;

import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.kaykys.producer.entity.MathCalculation;

@Component
public class MathEventProducer {
    private final String topic;
    private final KafkaTemplate<String, MathCalculation> kafkaTemplate;

    public MathEventProducer(
        KafkaTemplate<String, MathCalculation> kafkaTemplate,
        @Value("${spring.kafka.topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void calculate(MathCalculation mathCalculation) throws ExecutionException, InterruptedException, TimeoutException {
        kafkaTemplate.send(topic, UUID.randomUUID().toString(), mathCalculation).get(5000, TimeUnit.MILLISECONDS);
    }
}
