package com.neha.lostfound.repository;

import com.neha.lostfound.model.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostItemRepository
        extends JpaRepository<LostItem, Long> {
}