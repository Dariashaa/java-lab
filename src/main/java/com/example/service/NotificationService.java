package com.example.service;

import lombok.RequiredArgsConstructor;
import com.example.model.dto.NotificationDto;
import com.example.model.entity.Notification;
import com.example.model.entity.User;
import com.example.model.enums.NotificationChannel;
import com.example.model.enums.NotificationStatus;
import com.example.repository.NotificationRepository;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    @Transactional
    public Notification createNotification(NotificationDto request) {
        User user =
                userRepository.findById(request.getRecipientId()).orElseThrow();
        Notification notification = new Notification();
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        notification.setStatus(NotificationStatus.CREATED);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRecipient(user);
        notificationRepository.save(notification);
        return notification;
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }
    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id).orElseThrow();
    }
    public Notification updateNotification(Long id, NotificationDto request)
    {
        Notification notification =
                notificationRepository.findById(id).orElseThrow();
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());

        NotificationStatus newStatus = request.getStatus();
        NotificationStatus oldStatus = notification.getStatus();

        notification.setStatus(newStatus);

        if (newStatus == NotificationStatus.SENT && oldStatus != NotificationStatus.SENT) {
            notification.setSentAt(LocalDateTime.now());
        }

        return notificationRepository.save(notification);
    }
    public void deleteNotification(Long id) {
        Notification notification =
                notificationRepository.findById(id).orElseThrow();
        notificationRepository.delete(notification);
    }
    public List<Notification> getNotificationsByStatus(NotificationStatus
                                                               status) {
        return notificationRepository.findByStatus(status);
    }
    public List<Notification> getNotificationsByChannel(NotificationChannel
                                                                channel) {
        return notificationRepository.findByChannel(channel);
    }
    public List<Notification> getNotificationsByRecipientId(Long recipientId) {
        return notificationRepository.findByRecipientId(recipientId);
    }

    public List<Notification> getNotificationsByStatusAndChannel(NotificationStatus status,
                                                                 NotificationChannel channel) {
        return notificationRepository.findByStatusAndChannel(status, channel);
    }

    public List<Notification> getNotificationsByStatusOrderByCreatedAtAsc() {
        return notificationRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Notification> getNotificationsByRecipientIdAndStatus(Long recipientId,
                                                                     NotificationStatus status) {
        return notificationRepository.findByRecipientIdAndStatusCustom(recipientId, status);
    }

    @Transactional
    public Notification updateNotificationStatus(Long id, NotificationStatus newStatus) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Уведомление не найдено с id: " + id));

        notification.setStatus(newStatus);

        if (newStatus == NotificationStatus.SENT) {
            notification.setSentAt(LocalDateTime.now());
        }

        return notificationRepository.save(notification);
    }


}

