package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
