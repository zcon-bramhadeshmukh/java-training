package com.example.pagination.service;

import com.example.pagination.entity.Product;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductSpecs {

    public static Specification<Product> filter(String name, String category,
                                                BigDecimal minPrice, BigDecimal maxPrice, Boolean available) {

        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (name != null)
                predicates.add(cb.like(cb.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"));
            if (category != null)
                predicates.add(cb.equal(cb.lower(root.get("category")),
                        category.toLowerCase()));
            if (minPrice != null)
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            if (maxPrice != null)
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            if (available != null)
                predicates.add(cb.equal(root.get("available"), available));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}