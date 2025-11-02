package com.example.kafka_consumer_example.config;

import com.example.kafka_consumer_example.dto.Customer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuration class for Kafka Consumer with error handling deserializer.
 */
@Configuration
public class KafkaConsumerConfig {

    // Kafka Consumer configuration with error handling deserializer
    @Bean
    public Map<String, Object> consumerConfig() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                "localhost:9092");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class);

        // 1. Set the main value deserializer to the error-handling wrapper
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                ErrorHandlingDeserializer.class);

        // 2. Tell the error handler which deserializer to *actually* use (as a delegate)
        props.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS,
                JsonDeserializer.class.getName()); // Use .getName() for the property

        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);

        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, Customer.class);

        // 3. Configure the delegate JsonDeserializer (which you already did correctly!)
        props.put(JsonDeserializer.TRUSTED_PACKAGES,
                "com.example.kafka_consumer_example.dto");

        return props;
    }

    // ConsumerFactory using the above configuration
    @Bean
    public ConsumerFactory<String,Object> consumerFactory(){
        return new DefaultKafkaConsumerFactory<>(consumerConfig());
    }

    // KafkaListenerContainerFactory using the ConsumerFactory
    @Bean
    public KafkaListenerContainerFactory<ConcurrentMessageListenerContainer<String, Object>> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        return factory;
    }
}