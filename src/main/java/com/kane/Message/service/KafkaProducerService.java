package com.kane.Message.service;

import com.kane.Message.dto.UserRegisteredEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaProducerService {

  @Autowired KafkaTemplate<String, UserRegisteredEvent> kafkaTemplate;

  public void send(String topicName, String key, UserRegisteredEvent userRegisteredEvent) {
    var future = kafkaTemplate.send(topicName, key, userRegisteredEvent);
    future.whenComplete(
        (sendResult, exception) -> { // callback
          if (exception != null) {
            log.error(exception.getMessage());
            future.completeExceptionally(exception);
          } else {
            future.complete(sendResult);
          }
          log.info(
              "The id is : "
                  + userRegisteredEvent.getUserId()
                  + "User status to kafka topic: "
                  + userRegisteredEvent.getName());
        });
  }
}
