package com.example.techtestapi.techtestapi.repository;

import com.example.techtestapi.techtestapi.entity.Item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ItemRepository extends JpaRepository<Item,Integer>{
}
