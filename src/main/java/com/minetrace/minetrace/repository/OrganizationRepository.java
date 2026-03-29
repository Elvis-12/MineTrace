package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {
}
