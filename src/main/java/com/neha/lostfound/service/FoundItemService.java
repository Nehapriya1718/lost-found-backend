package com.neha.lostfound.service;

import com.neha.lostfound.model.FoundItem;
import com.neha.lostfound.repository.FoundItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoundItemService {

    @Autowired
    private FoundItemRepository repository;

    public FoundItem saveItem(FoundItem item) {
        return repository.save(item);
    }

    public List<FoundItem> getAllItems() {
        return repository.findAll();
    }
}