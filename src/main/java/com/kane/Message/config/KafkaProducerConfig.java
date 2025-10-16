package com.kane.Message.config;

import com.kane.Message.dto.UserRegisteredEvent;
import java.util.HashMap;
import java.util.Map;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

@Configuration
public class KafkaProducerConfig {

  @Bean
  public ProducerFactory<String, UserRegisteredEvent> producerFactory() { // create producer
    // Configure how the producer connects to Kafka and how to serialize data.
    Map<String, Object> configProps = new HashMap<>();
    configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
    configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
    return new DefaultKafkaProducerFactory<>(
        configProps); // Spring Kafka will use this factory to create Kafka Producer.
  }

  @Bean
  public KafkaTemplate<String, UserRegisteredEvent>
      kafkaTemplate() { // KafkaTemplate is a class that Spring Kafka provides to send messages to
    // Kafka.
    return new KafkaTemplate<>(producerFactory());
  }
}
