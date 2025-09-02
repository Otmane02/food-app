package com.aababou.FoodApp.menu.dtos;

import com.aababou.FoodApp.category.entity.Category;
import com.aababou.FoodApp.review.dtos.ReviewDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.stripe.model.Review;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

/*
author otman
    */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MenuDto {

    private Long id;
    @NotBlank(message = "A name is Required")
    private String name;

    private String description;

    @NotBlank(message = "Price is Required")
    @Positive(message = "Price must Be Positive")
    private BigDecimal price;

    private String imageUrl;

    @NotNull(message = "Category Id is Required")
    private Long categoryId;

    private MultipartFile imageFile;


    private List<ReviewDto> reviews;
}
