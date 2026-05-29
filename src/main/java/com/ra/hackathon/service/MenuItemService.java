package com.ra.hackathon.service;

import com.ra.hackathon.model.dto.MenuItemRequest;
import com.ra.hackathon.model.dto.MenuItemResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MenuItemService {
    Page<MenuItemResponse> getMenuItems(int page, int size);
    MenuItemResponse createMenuItem(MenuItemRequest menuItemRequest);
    MenuItemResponse getItemById(Long id);
    MenuItemResponse updateMenuItem(Long id, MenuItemRequest menuItemRequest);
    MenuItemResponse patchMenuItem(Long id, MenuItemRequest menuItemRequest);
    MenuItemResponse deleteMenuItem(Long id);
}
