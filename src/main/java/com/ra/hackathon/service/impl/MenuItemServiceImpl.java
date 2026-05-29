package com.ra.hackathon.service.impl;

import com.ra.hackathon.exception.MenuItemNotFound;
import com.ra.hackathon.mapper.MenuItemMapper;
import com.ra.hackathon.model.dto.MenuItemRequest;
import com.ra.hackathon.model.dto.MenuItemResponse;
import com.ra.hackathon.model.entity.MenuItem;
import com.ra.hackathon.repository.MenuItemRepository;
import com.ra.hackathon.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {
    private final MenuItemRepository menuItemRepository;
    private final MenuItemMapper menuItemMapper;

    @Override
    public Page<MenuItemResponse> getMenuItems(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MenuItem> menuItems = menuItemRepository.findAll(pageable);
        List<MenuItem> content = menuItems.getContent();
        List<MenuItemResponse> contentResult = content.stream().map(menuItemMapper::ormToMedicationResponse).toList();
        return new PageImpl<>(contentResult, pageable, menuItems.getTotalElements());
    }

    @Override
    public MenuItemResponse createMenuItem(MenuItemRequest menuItemRequest) {
        MenuItem menuItem = menuItemMapper.dtoToMenuItem(menuItemRequest);
        MenuItem savedMenuItem = menuItemRepository.save(menuItem);
        return  menuItemMapper.ormToMedicationResponse(savedMenuItem);
    }

    @Override
    public MenuItemResponse getItemById(Long id) {
        return menuItemMapper.ormToMedicationResponse(menuItemRepository.getById(id));
    }

    @Override
    public MenuItemResponse updateMenuItem(Long id, MenuItemRequest menuItemRequest) {
        menuItemRepository.findById(id).orElseThrow(()->new MenuItemNotFound("Không tìm thấy món ăn có mã " + id));

        MenuItem menuItem = menuItemMapper.dtoToMenuItem(menuItemRequest);
        menuItem.setId(id);
        MenuItem savedMenuItem = menuItemRepository.save(menuItem);
        return  menuItemMapper.ormToMedicationResponse(savedMenuItem);
    }

    @Override
    public MenuItemResponse patchMenuItem(Long id, MenuItemRequest menuItemRequest) {
        MenuItem menuItem = menuItemRepository.findById(id).orElseThrow(() -> new MenuItemNotFound("Không tìm thấy món ăn có mã: " + id));
            menuItem.setDeleted(menuItemRequest.isDeleted());
        if(menuItemRequest.getName()!=null && !menuItemRequest.getName().isBlank()){
            menuItem.setName(menuItemRequest.getName());
        }
        if(menuItemRequest.getStatus()!=null){
            menuItem.setStatus(menuItemRequest.getStatus());
        }
        if(menuItemRequest.getCategory()!=null && !menuItemRequest.getCategory().isBlank()){
            menuItem.setCategory(menuItemRequest.getCategory());
        }
        if(menuItemRequest.getPrice()!=null && menuItemRequest.getPrice()>0){
            menuItem.setPrice(menuItemRequest.getPrice());
        }
        MenuItem result = menuItemRepository.save(menuItem);
        return menuItemMapper.ormToMedicationResponse(result);
    }

    @Override
    public MenuItemResponse deleteMenuItem(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id).orElseThrow(()->new MenuItemNotFound("Không tìm thấy món ăn với mã " + id));
        menuItemRepository.delete(menuItem);
        return menuItemMapper.ormToMedicationResponse(menuItem);
    }
    public MenuItemResponse ormToMenuItemResponse(MenuItem menuItem){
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
