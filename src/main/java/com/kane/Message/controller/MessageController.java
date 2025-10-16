package com.kane.Message.controller;

import com.kane.Message.dto.UserRegisteredEvent;
import com.kane.Message.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {
  private final KafkaProducerService kafkaProducerService;

  @PostMapping("/event")
  ResponseEntity<String> event(@RequestBody UserRegisteredEvent userRegisteredEvent) {
    log.info("Received event for user: " + userRegisteredEvent.getUserId());
    try {
      kafkaProducerService.send(
          "transaction-topic", userRegisteredEvent.getUserId(), userRegisteredEvent);
      return ResponseEntity.ok("Event sent");
    } catch (Exception e) {
      log.error("Error while sending event", e);
      return ResponseEntity.internalServerError().body("Failed to send event: " + e.getMessage());
    }
  }
}
