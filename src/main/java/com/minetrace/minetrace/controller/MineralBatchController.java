package com.minetrace.minetrace.controller;

import com.minetrace.minetrace.service.MineralBatchService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batches")
public class MineralBatchController {

    private final MineralBatchService mineralBatchService;

    public MineralBatchController(MineralBatchService mineralBatchService) {
        this.mineralBatchService = mineralBatchService;
    }
}
