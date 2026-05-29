package com.ra.hackathon.model.dto;

import com.ra.hackathon.model.entity.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MenuItemResponse {
    private Long id;
    private String name;
    private String category;
    private Double price;
    private ItemStatus status;
    private boolean isDeleted;
}
