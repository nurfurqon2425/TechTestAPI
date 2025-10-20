package com.example.techtestapi.techtestapi.service;

import com.example.techtestapi.techtestapi.entity.Inventory;
import java.util.List;

public interface InventoryService {

    Inventory saveInventory(Inventory inventory);

    Inventory fetchInventoryById(Integer id);

    List<Inventory> fetchInventoryList();

    List<Inventory> fetchInventoryList(Integer pageNumber, Integer pageSize);

    Inventory updateInventory(Inventory inventory, Integer id);

    void deleteInventoryById(Integer id);
}
