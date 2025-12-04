package com.kaykys.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

import com.kaykys.entity.MathCalculation;
import com.kaykys.service.MathService;

@Component
public class MathConsumer {

    private final MathService mathService;
    public MathConsumer(MathService mathService) {
        this.mathService = mathService;
    }
    
    @RetryableTopic(
        backoff = @Backoff(delay = 15000, multiplier = 2.0, maxDelay = 54000),
        topicSuffixingStrategy = TopicSuffixingStrategy.SUFFIX_WITH_INDEX_VALUE
    )
    @KafkaListener(
        topics = "math-topic",
        groupId = "consumer2-group"
    )
    public void consumer(@Payload ConsumerRecord<String, MathCalculation> calculationRecord) {
        MathCalculation calculation = calculationRecord.value();
        String key = calculationRecord.key();

        double result = mathService.calculate(calculation);

        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println("Consumer 2 - Key: " + key);
        System.out.printf(
            "RESULT: %f %s %f = %.5f\n",
            calculation.number1(),
            calculation.operation(),
            calculation.number2(),
            result
        );
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }
}
