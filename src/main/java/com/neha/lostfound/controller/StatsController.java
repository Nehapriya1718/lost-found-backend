package com.neha.lostfound.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.neha.lostfound.repository.FoundItemRepository;
import com.neha.lostfound.repository.LostItemRepository;

@RestController
@RequestMapping("/stats")
@CrossOrigin("*")
public class StatsController {

    @Autowired
    private LostItemRepository lostRepo;

    @Autowired
    private FoundItemRepository foundRepo;

    @GetMapping
    public Map<String, Long> getStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("lostItems", lostRepo.count());
        stats.put("foundItems", foundRepo.count());

        stats.put(
            "recoveredItems",
            foundRepo.findAll()
                .stream()
                .filter(item ->
                    "Recovered".equals(item.getStatus()))
                .count()
        );

        return stats;
    }
}