package com.example.techtestapi.techtestapi.controller;

import com.example.techtestapi.techtestapi.entity.Inventory;
import com.example.techtestapi.techtestapi.service.InventoryService;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class InventoryController {
    @Autowired private InventoryService inventoryService;

    @PostMapping("/inventories")
    public Inventory saveInventory(@Valid @RequestBody Inventory inventory)
    {
        return inventoryService.saveInventory(inventory);
    }

    @GetMapping("/inventories/{id}")
    public Inventory fetchInventoryList(@PathVariable Integer id)
    {
        return inventoryService.fetchInventoryById(id);
    }

    @GetMapping("/inventories")
    public List<Inventory> fetchInventoryList()
    {
        return inventoryService.fetchInventoryList();
    }

    @GetMapping("/inventories/{pageNumber}/{pageSize}")
    public List<Inventory> fetchInventoryList(@PathVariable Integer pageNumber, @PathVariable Integer pageSize)
    {
        return inventoryService.fetchInventoryList(pageNumber, pageSize);
    }

    @PutMapping("/inventories/{id}")
    public Inventory  updateItem(@RequestBody Inventory inventory, @PathVariable Integer id)
    {
        return inventoryService.updateInventory(inventory, id);
    }

    @DeleteMapping("/inventories/{id}")
    public String deleteItemById(@PathVariable Integer id)
    {
        inventoryService.deleteInventoryById(id);
        return "Deleted Successfully";
    }
}
