package com.example.pagination.controller;

import com.example.pagination.entity.Product;
import com.example.pagination.model.ProductSummary;
import com.example.pagination.service.ProductService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // full objects
    @GetMapping
    public PagedModel<Product> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Boolean available,
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {

        return new PagedModel<>(service.getAll(
                name, category, minPrice, maxPrice, available, pageable));
    }

    // projected objects
    @GetMapping("/summary")
    public PagedModel<ProductSummary> getSummaries(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Boolean available,
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {

        return new PagedModel<>(service.getSummaries(
                name, category, minPrice, maxPrice, available, pageable));
    }
}

/*

Test Case	        Request URL	                                                                Expected Result
Default page	    /api/products	                                                            5 items, 15 total, 3 pages
Second page	        /api/products?page=1&size=5	                                                IDs 6 to 10
Sorting	            /api/products?sort=price,desc&size=3	                                    Monitor, Office Chair, Study Table
Multi-sort	        /api/products?sort=category,asc&sort=price,desc&size=15	                    Grouped by category, costliest first
Category filter	    /api/products?category=electronics	                                        5 items
Price range	        /api/products?minPrice=500&maxPrice=2000	                                5 items
Name search	        /api/products?name=desk	                                                    Desk Organizer
Everything together	/api/products/summary?category=Electronics&available=true&sort=price,asc	4 items with only id, name, price
Invalid sort	    /api/products?sort=abc	                                                    400 Bad Request
 */