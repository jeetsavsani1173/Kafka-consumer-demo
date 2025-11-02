package com.example.kafka_consumer_example.consumer;

import com.example.kafka_consumer_example.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Kafka message listener that consumes messages from a specified topic.
 */
@Service
public class KafkaMessageListener {

    private static final Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);

    @KafkaListener(topics = "${kafka.topic}",groupId = "${kafka.group-id}")
    public void consumeEvents(Customer customer) {
        log.info("consumer consume the events {} ", customer.toString());
    }

//    @KafkaListener(topics = "${kafka.topic}", groupId = "${kafka.group-id}")
//    public void consume1(String message) {
//        log.info("consumer1 consume the message {} ", message);
//    }
//
//    @KafkaListener(topics = "${kafka.topic}", groupId = "${kafka.group-id}")
//    public void consume2(String message) {
//        log.info("consumer2 consume the message {} ", message);
//    }
//
//    @KafkaListener(topics = "${kafka.topic}", groupId = "${kafka.group-id}")
//    public void consume3(String message) {
//        log.info("consumer3 consume the message {} ", message);
//    }
//
//    @KafkaListener(topics = "${kafka.topic}", groupId = "${kafka.group-id}")
//    public void consume4(String message) {
//        log.info("consumer4 consume the message {} ", message);
//    }
}
