package com.GammaLabs.DistributedNotificationSystem.model;

import com.GammaLabs.DistributedNotificationSystem.model.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "notifications")
@Data

//@AllArgsConstructor
//@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class Notification {

    @Id
    private ObjectId id;
    private String userId;
    private String message;
    private NotificationType type;
    private LocalDateTime timestamp;
    private boolean delivered;
    private String rideId;
}
