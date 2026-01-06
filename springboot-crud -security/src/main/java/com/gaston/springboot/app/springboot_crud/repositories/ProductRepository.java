package com.gaston.springboot.app.springboot_crud.repositories;

import org.springframework.data.repository.CrudRepository;

import com.gaston.springboot.app.springboot_crud.entities.Product;

public interface ProductRepository  extends CrudRepository<Product, Long> {
    // No additional methods are needed for basic CRUD operations
    boolean existsBySku(String sku); // Check if SKU already exists
    //metodo basado en el nombre del metodo , para buscar por sku
}
