package com.GammaLabs.DistributedNotificationSystem.dto;

import com.GammaLabs.DistributedNotificationSystem.model.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastRequest {
    private List<String> userIds;
    private String message;
    private NotificationType type;
}

