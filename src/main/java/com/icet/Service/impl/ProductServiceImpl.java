package com.icet.Service.impl;

import com.icet.Repository.ProductRepository;
import com.icet.Service.ProductService;
import com.icet.dto.ProductDTO;
import com.icet.entity.PrductEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    ModelMapper modelMapper=new ModelMapper();

    private final ProductRepository repository;
    private  final ObjectMapper mapper;

    @Override
    public void addProduct(ProductDTO productDTO) {
        repository.save(mapper.convertValue(productDTO, PrductEntity.class));
    }

    @Override
    public void updateProduct(ProductDTO productDTO) {

    }

    @Override
    public List<ProductDTO> getAll() {
        Iterable<PrductEntity> ProductEntity = repository.findAll();
        ArrayList<ProductDTO> ProductList = new ArrayList<>();
        ProductEntity.forEach(prductEntity -> ProductList.add(mapper.convertValue(prductEntity, ProductDTO.class)));

        return ProductList;
    }

    @Override
    public List<ProductDTO> getByName(String name) {

        return Collections.singletonList(modelMapper.map(repository.findByName(name), ProductDTO.class));
    }

    @Override
    public List<ProductDTO> getById(Integer id) {


        return Collections.singletonList(modelMapper.map(repository.findById(id), ProductDTO.class));
    }

}
