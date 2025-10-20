package com.example.techtestapi.techtestapi.service;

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

public class ItemServiceImplementation implements ItemService {
    @Autowired
    private ItemRepository itemRepository;

    @Override
    public Item saveItem(Item item)
    {
        return itemRepository.save(item);
    }

    @Override 
    public Item fetchItemById(Integer id)
    {
        return (Item) itemRepository.findById(id).get();
    }

    @Override 
    public List<Item> fetchItemList()
    {
        return (List<Item>) itemRepository.findAll();
    }

    @Override 
    public List<Item> fetchItemList(Integer pageNumber, Integer pageSize)
    {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Item> result = itemRepository.findAll(pageable);

        return result.getContent();
    }

    @Override
    public Item updateItem(Item item, Integer id)
    {
        Item itemDB = itemRepository.findById(id).get();

        if (Objects.nonNull(item.getName()) && !"".equalsIgnoreCase(item.getName())) {
            itemDB.setName(item.getName());
        }

        if (Objects.nonNull(item.getPrice())) {
            itemDB.setPrice(item.getPrice());
        }

        if (Objects.nonNull(item.getStock())) {
            itemDB.setStock(item.getStock());
        }

        return itemRepository.save(itemDB);
    }

    // Delete operation
    @Override
    public void deleteItemById(Integer id)
    {
        itemRepository.deleteById(id);
    }
}
