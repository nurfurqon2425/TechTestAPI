package com.example.techtestapi.techtestapi.service;

import com.example.techtestapi.techtestapi.entity.Item;
import java.util.List;

public interface ItemService {

    Item saveItem(Item item);

    Item fetchItemById(Integer id);

    List<Item> fetchItemList();

    List<Item> fetchItemList(Integer pageNumber, Integer pageSize);

    Item updateItem(Item item, Integer id);

    void deleteItemById(Integer id);
}
