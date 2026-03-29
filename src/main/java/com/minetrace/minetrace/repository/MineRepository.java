package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.Mine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MineRepository extends JpaRepository<Mine, Long> {
}
