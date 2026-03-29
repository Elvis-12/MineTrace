package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
