package org.jordisem3.jordisemester3.Controller;

import lombok.AllArgsConstructor;
import org.jordisem3.jordisemester3.DataLayer.entity.MessageEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.MessageRepository;
import org.jordisem3.jordisemester3.Dtos.NotificationMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.Message;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/notifications")
public class NotificationController {
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepository messageRepository;

    @PostMapping
    public ResponseEntity<Void> sendNotification(@RequestBody NotificationMessage message) {
        // Save to database
        MessageEntity savedMessage = messageRepository.save(
                MessageEntity.builder()
                        .text(message.getText())
                        .fromUser("Perfect Cinema")
                        .toUser(message.getTo())
                        .build()
        );

        // Broadcast to WebSocket
        messagingTemplate.convertAndSend("/topic/notifications", savedMessage);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @GetMapping("/history")
    public ResponseEntity<?> getMessageHistory() {
        try {
            List<MessageEntity> messages = messageRepository.findAll();
            return ResponseEntity.ok(messages);
        } catch (Exception e) {
            // Log errors for debugging
            System.err.println("Error fetching message history: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching messages.");
        }
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')") // Restrict access to users with the "ADMIN" role
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        if (!messageRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        messageRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}