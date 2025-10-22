package com.GammaLabs.DistributedNotificationSystem.dto;


import com.GammaLabs.DistributedNotificationSystem.model.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest {
    private String userId;
    private String rideId;
    private String message;
    private NotificationType type; // EMAIL, SMS, APP
}