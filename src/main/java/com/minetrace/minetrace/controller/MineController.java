package com.minetrace.minetrace.controller;

import com.minetrace.minetrace.service.MineService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mines")
public class MineController {

    private final MineService mineService;

    public MineController(MineService mineService) {
        this.mineService = mineService;
    }
}
