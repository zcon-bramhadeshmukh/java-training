package com.example.pagination.service;

import com.example.pagination.entity.Product;
import com.example.pagination.model.ProductSummary;
import com.example.pagination.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Set;

@Service
public class ProductService {

    private static final Set<String> SORTABLE = Set.of("id", "name", "category", "price");

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Page<Product> getAll(String name, String category, BigDecimal minPrice,
                                BigDecimal maxPrice, Boolean available, Pageable pageable) {

        validateSort(pageable);
        Specification<Product> spec =
                ProductSpecs.filter(name, category, minPrice, maxPrice, available);
        return repository.findAll(spec, pageable);
    }

    public Page<ProductSummary> getSummaries(String name, String category, BigDecimal minPrice,
                                             BigDecimal maxPrice, Boolean available, Pageable pageable) {

        validateSort(pageable);
        Specification<Product> spec =
                ProductSpecs.filter(name, category, minPrice, maxPrice, available);
        return repository.findBy(spec,
                q -> q.as(ProductSummary.class).page(pageable));
    }

    private void validateSort(Pageable pageable) {
        pageable.getSort().forEach(order -> {
            if (!SORTABLE.contains(order.getProperty()))
                throw new InvalidSortException(order.getProperty());
        });
    }
}
