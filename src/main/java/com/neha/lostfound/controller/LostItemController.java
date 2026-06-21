package com.neha.lostfound.controller;

import com.neha.lostfound.model.LostItem;
import com.neha.lostfound.repository.LostItemRepository;
import com.neha.lostfound.service.LostItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/lost")
@CrossOrigin("*")
public class LostItemController {

    @Autowired
    private LostItemService service;

    @Autowired
    private LostItemRepository repository;

    @PostMapping
    public LostItem saveItem(
            @RequestBody LostItem item) {

        return service.saveItem(item);
    }

    @GetMapping
    public List<LostItem> getAllItems() {

        return service.getAllItems();
    }

    @PutMapping("/recover/{id}")
    public LostItem markRecovered(
            @PathVariable Long id) {

        LostItem item =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Item Not Found"));

        item.setStatus("Recovered");

        item.setRecoveredDate(
                LocalDate.now().toString());

        return repository.save(item);
    }
}