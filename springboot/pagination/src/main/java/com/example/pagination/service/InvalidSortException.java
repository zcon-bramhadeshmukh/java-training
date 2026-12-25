package com.example.pagination.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidSortException extends RuntimeException {

    public InvalidSortException(String property) {
        super("Cannot sort by: " + property);
    }
}