package com.example.cmc.controller;


import com.example.cmc.dto.BedDashboardDto;
import com.example.cmc.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beds")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BedController {

    @Autowired
    private  BedService bedService;

    @GetMapping("/dashboard")
    public List<BedDashboardDto> dashboard() {
        return bedService.dashboard();
    }
}
