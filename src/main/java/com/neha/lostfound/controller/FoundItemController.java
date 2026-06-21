package com.neha.lostfound.controller;

import com.neha.lostfound.model.FoundItem;
import com.neha.lostfound.repository.FoundItemRepository;
import com.neha.lostfound.service.FoundItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/found")
@CrossOrigin("*")
public class FoundItemController {

    @Autowired
    private FoundItemService service;

    @Autowired
    private FoundItemRepository repository;

    @PostMapping
    public FoundItem saveItem(
            @RequestBody FoundItem item) {

        return service.saveItem(item);
    }

    @GetMapping
    public List<FoundItem> getAllItems() {

        return service.getAllItems();
    }

    @GetMapping("/matches")
    public List<FoundItem> getMatches(
            @RequestParam String itemName) {

        return repository
                .findByItemNameContainingIgnoreCase(
                        itemName
                );
    }
}