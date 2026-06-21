package com.neha.lostfound.service;

import com.neha.lostfound.model.LostItem;
import com.neha.lostfound.repository.LostItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LostItemService {

    @Autowired
    private LostItemRepository repository;

    public LostItem saveItem(LostItem item) {
        return repository.save(item);
    }

    public List<LostItem> getAllItems() {
        return repository.findAll();
    }
}