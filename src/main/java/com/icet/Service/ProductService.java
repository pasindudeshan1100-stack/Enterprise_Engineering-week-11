package com.icet.Service;

import com.icet.dto.ProductDTO;

import java.util.List;

public interface ProductService {
    void addProduct(ProductDTO productDTO);
    void updateProduct(ProductDTO productDTO);
    List<ProductDTO> getAll();
    List<ProductDTO> getByName(String name);
    List<ProductDTO> getById(Integer id);
}
