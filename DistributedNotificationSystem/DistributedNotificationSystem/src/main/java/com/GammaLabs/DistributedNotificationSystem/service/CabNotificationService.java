package com.GammaLabs.DistributedNotificationSystem.service;

import com.GammaLabs.DistributedNotificationSystem.dto.BroadcastRequest;
import com.GammaLabs.DistributedNotificationSystem.dto.NotificationRequest;
import com.GammaLabs.DistributedNotificationSystem.model.Notification;
import com.GammaLabs.DistributedNotificationSystem.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CabNotificationService {
//    public void sendNotification(NotificationRequest request) {
//    }
//
//    public void sendBroadcast(BroadcastRequest request) {
//    }
//
//    public List<Notification> getUserNotifications(String userId) {
//    }

    private final KafkaProducerService kafkaProducerService;
    private final NotificationRepository notificationRepository;

    public void sendNotification(NotificationRequest request) {
        // Convert DTO to entity
        Notification notification = Notification.builder()
                  .delivered(false).build();

//                .userId(request.getUserId())
//                .rideId(request.getRideId())
//                .message(request.getMessage())
//                .type(request.getType())
//                .timestamp(LocalDateTime.now())
//                .delivered(false) // initially false, consumer updates later
//                .build();


        // Save to DB
        notificationRepository.save(notification);

        // Send to Kafka
        kafkaProducerService.send(notification);
    }

    public void sendBroadcast(BroadcastRequest request) {
        request.getUserIds().forEach(userId -> {
            Notification notification = Notification.builder()
                    .userId(userId)
                    .message(request.getMessage())
                    .type(request.getType())
                    .timestamp(LocalDateTime.now())
                    .delivered(false)
                    .build();

            notificationRepository.save(notification);
            kafkaProducerService.send(notification);
        });
    }

    public List<Notification> getUserNotifications(String userId) {
        return notificationRepository.findByUserId(userId);
    }
}

