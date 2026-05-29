package com.ra.hackathon.controller;


import com.ra.hackathon.model.dto.ApiDataResponse;
import com.ra.hackathon.model.dto.MenuItemRequest;
import com.ra.hackathon.model.dto.MenuItemResponse;
import com.ra.hackathon.model.entity.MenuItem;
import com.ra.hackathon.service.MenuItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/menu_items")
@RequiredArgsConstructor
public class MenuItemController {
    private final MenuItemService menuItemService;

    @GetMapping()
    public ResponseEntity<ApiDataResponse<Page<MenuItemResponse>>> getMenuItemsPage(@RequestParam(name = "page", defaultValue = "1") Integer page) {
        Integer pageSize = 5;
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách món ăn trang " + page + " thành công",
                menuItemService.getMenuItems(page - 1, pageSize),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> getMenuItemById(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy món ăn với mã " + id + " thành công",
                menuItemService.getItemById(id),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> insertMenuItem(@Valid @RequestBody MenuItemRequest menuItemRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới món ăn thành công",
                menuItemService.createMenuItem(menuItemRequest),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> updateMenuItem(@PathVariable Long id, @Valid @RequestBody MenuItemRequest menuItemRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật món ăn thành công",
                menuItemService.updateMenuItem(id, menuItemRequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> updatePartialMenuItem(@PathVariable Long id, @RequestBody MenuItemRequest menuItemRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật món ăn thành công",
                menuItemService.patchMenuItem(id, menuItemRequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> deleteMenuItem(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xoá món ăn thành công",
                menuItemService.deleteMenuItem(id),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}

