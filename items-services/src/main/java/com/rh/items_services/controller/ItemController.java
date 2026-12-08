package com.rh.items_services.controller;

import com.rh.items_services.model.dto.ItemRequest;
import com.rh.items_services.model.dto.ItemResponse;
import com.rh.items_services.service.ItemService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items/v1")
public class ItemController{

    private final ItemService itemService;

    ItemController(ItemService itemService){
        this.itemService = itemService;

    }

    @PostMapping(path = "/add")
    @ResponseStatus(HttpStatus.CREATED)
    public void addItem (@RequestBody ItemRequest itemRequest){
        this.itemService.addItem(itemRequest);
    }

    @GetMapping(path = "/list")
    @ResponseStatus(HttpStatus.OK)
    public List<ItemResponse> getAllItems(){
        return this.itemService.getAllItems();
    }
}
