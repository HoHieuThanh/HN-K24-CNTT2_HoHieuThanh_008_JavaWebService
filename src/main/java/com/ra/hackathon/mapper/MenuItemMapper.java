package com.ra.hackathon.mapper;

import com.ra.hackathon.model.dto.MenuItemRequest;
import com.ra.hackathon.model.dto.MenuItemResponse;
import com.ra.hackathon.model.entity.MenuItem;
import org.springframework.stereotype.Component;

@Component
public class MenuItemMapper {
    public MenuItem dtoToMenuItem(MenuItemRequest menuItemRequest){
        return MenuItem.builder()
                .name(menuItemRequest.getName())
                .category(menuItemRequest.getCategory())
                .price(menuItemRequest.getPrice())
                .status(menuItemRequest.getStatus())
                .isDeleted(menuItemRequest.isDeleted())
                .build();
    }

    public MenuItemResponse ormToMedicationResponse(MenuItem menuItem){
        return MenuItemResponse.builder()
                .id(menuItem.getId())
                .name(menuItem.getName())
                .category(menuItem.getCategory())
                .price(menuItem.getPrice())
                .status(menuItem.getStatus())
                .isDeleted(menuItem.isDeleted())
                .build();
    }
}
