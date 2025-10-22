package com.GammaLabs.DistributedNotificationSystem.controller;

import com.GammaLabs.DistributedNotificationSystem.dto.BroadcastRequest;
import com.GammaLabs.DistributedNotificationSystem.dto.NotificationRequest;
import com.GammaLabs.DistributedNotificationSystem.model.Notification;
import com.GammaLabs.DistributedNotificationSystem.service.CabNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
//@RequiredArgsConstructor
public class NotificationController {

    private final CabNotificationService notificationService;

    public NotificationController(CabNotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/ride-booked")
    public ResponseEntity<String> rideBooked(@RequestBody NotificationRequest request) {
        notificationService.sendNotification(request);
        return ResponseEntity.ok("Ride booked notification sent");
    }

    @PostMapping("/ride-started")
    public ResponseEntity<String> rideStarted(@RequestBody NotificationRequest request) {
        notificationService.sendNotification(request);
        return ResponseEntity.ok("Ride started notification sent");
    }

    @PostMapping("/ride-completed")
    public ResponseEntity<String> rideCompleted(@RequestBody NotificationRequest request) {
        notificationService.sendNotification(request);
        return ResponseEntity.ok("Ride completed notification sent");
    }

    @PostMapping("/payment-confirmed")
    public ResponseEntity<String> paymentConfirmed(@RequestBody NotificationRequest request) {
        notificationService.sendNotification(request);
        return ResponseEntity.ok("Payment confirmation notification sent");
    }

    @PostMapping("/broadcast")
    public ResponseEntity<String> broadcast(@RequestBody BroadcastRequest request) {
        notificationService.sendBroadcast(request);
        return ResponseEntity.ok("Broadcast sent");
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Notification>> getUserHistory(@PathVariable String userId) {
        return ResponseEntity.ok(notificationService.getUserNotifications(userId));
    }

    @PostMapping("/driver-update")
    public ResponseEntity<String> driverUpdate(@RequestBody NotificationRequest request) {
        notificationService.sendNotification(request);
        return ResponseEntity.ok("Driver update notification sent");
    }
}


