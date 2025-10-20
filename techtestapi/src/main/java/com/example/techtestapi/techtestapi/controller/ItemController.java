package com.example.techtestapi.techtestapi.controller;

import com.example.techtestapi.techtestapi.entity.Item;
import com.example.techtestapi.techtestapi.service.ItemService;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class ItemController {
    @Autowired private ItemService itemService;

    @PostMapping("/items")
    public Item saveItem(@Valid @RequestBody Item item)
    {
        return itemService.saveItem(item);
    }

    @GetMapping("/items/{id}")
    public Item fetchItemById(@PathVariable Integer id)
    {
        return itemService.fetchItemById(id);
    }

    @GetMapping("/items")
    public List<Item> fetchItemList()
    {
        return itemService.fetchItemList();
    }

    @GetMapping("/items/{pageNumber}/{pageSize}")
    public List<Item> fetchItemList(@PathVariable Integer pageNumber, @PathVariable Integer pageSize)
    {
        return itemService.fetchItemList(pageNumber, pageSize);
    }

    @PutMapping("/items/{id}")
    public Item  updateItem(@RequestBody Item item, @PathVariable Integer id)
    {
        return itemService.updateItem(item, id);
    }

    @DeleteMapping("/items/{id}")
    public String deleteItemById(@PathVariable Integer id)
    {
        itemService.deleteItemById(id);
        return "Deleted Successfully";
    }
}
