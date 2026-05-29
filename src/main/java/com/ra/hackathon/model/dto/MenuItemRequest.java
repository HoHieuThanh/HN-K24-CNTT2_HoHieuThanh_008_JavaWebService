package com.ra.hackathon.model.dto;

import com.ra.hackathon.model.entity.ItemStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MenuItemRequest {
    @NotBlank(message = "Tên món không được để trống !")
    private String name;

    @NotBlank(message = "Danh mục món không được để trống !")
    private String category;

    @Min(value = 1, message = "Giá phải lớn hơn 0")
    private Double price;

    @NotNull(message = "Trạng thái xoá không được để trống !")
    private boolean isDeleted;

    @NotNull(message = "Trạng thái món không được để trống !")
    private ItemStatus status;
}
