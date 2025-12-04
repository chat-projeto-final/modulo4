package com.kaykys.producer.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TopicConfig {

    @Bean
    public NewTopic topic(
        @Value("${spring.kafka.topic}") String name,
        @Value("${spring.kafka.partitions}") int partitions,
        @Value("${spring.kafka.replicas}") short replicas
    ) {
        return new NewTopic(
            name,
            partitions,
            replicas
        );
    }

}
