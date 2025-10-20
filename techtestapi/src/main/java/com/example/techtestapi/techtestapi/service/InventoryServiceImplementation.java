package com.example.techtestapi.techtestapi.service;

import com.example.techtestapi.techtestapi.entity.Inventory;
import com.example.techtestapi.techtestapi.repository.InventoryRepository;
import com.example.techtestapi.techtestapi.entity.Item;
import com.example.techtestapi.techtestapi.repository.ItemRepository;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

@Service

public class InventoryServiceImplementation implements InventoryService {
    @Autowired
    private InventoryRepository inventoryRepository;
    @Autowired
    private ItemRepository itemRepository;

    @Override
    public Inventory saveInventory(Inventory inventory)
    {
        Item itemDB = itemRepository.findById(inventory.getItemId()).get();

        if(inventory.getType().toString().equals("T"))
                itemDB.setStock(itemDB.getStock() + inventory.getQty());
            else if(inventory.getType().toString().equals("W"))
                itemDB.setStock(itemDB.getStock() - inventory.getQty());

        return inventoryRepository.save(inventory);
    }

    @Override
    public Inventory fetchInventoryById(Integer id)
    {
        return (Inventory) inventoryRepository.findById(id).get();
    }

    @Override 
    public List<Inventory> fetchInventoryList()
    {
        return (List<Inventory>) inventoryRepository.findAll();
    }

    @Override 
    public List<Inventory> fetchInventoryList(Integer pageNumber, Integer pageSize)
    {
        Pageable pageable = PageRequest.of(pageNumber,pageSize);
        Page<Inventory> result = inventoryRepository.findAll(pageable);
        
        return result.getContent();
    }

    @Override
    public Inventory updateInventory(Inventory inventory, Integer id)
    {
        Inventory inventoryDB = inventoryRepository.findById(id).get();
        Item itemDB = itemRepository.findById(inventoryDB.getItemId()).get();

        if (Objects.nonNull(inventory.getType()) && !"".equalsIgnoreCase(inventory.getType())) {
            inventoryDB.setType(inventory.getType());
        }

        if (Objects.nonNull(inventory.getQty())) {
            inventoryDB.setQty(inventory.getQty());
            
            if(inventoryDB.getType().toString().equals("T"))
                itemDB.setStock(itemDB.getStock() + inventoryDB.getQty());
            else if(inventoryDB.getType().toString().equals("W"))
                itemDB.setStock(itemDB.getStock() - inventoryDB.getQty());
        }

        if (Objects.nonNull(inventory.getItemId())) {
            inventoryDB.setItemId(inventory.getItemId());
        }

        itemRepository.save(itemDB);

        return inventoryRepository.save(inventoryDB);
    }

    // Delete operation
    @Override
    public void deleteInventoryById(Integer id)
    {
        inventoryRepository.deleteById(id);
    }
}
