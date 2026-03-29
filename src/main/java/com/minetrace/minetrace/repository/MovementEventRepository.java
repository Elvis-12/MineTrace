package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.MineralBatch;
import com.minetrace.minetrace.model.MovementEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovementEventRepository extends JpaRepository<MovementEvent, Long> {

    List<MovementEvent> findByBatch(MineralBatch batch);
}
