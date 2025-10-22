package com.GammaLabs.DistributedNotificationSystem.repository;

import com.GammaLabs.DistributedNotificationSystem.model.Notification;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface NotificationRepository extends MongoRepository<Notification, ObjectId> {
    List<Notification> findByUserId(String userId);
}

