package com.icet.Controller;

import com.icet.Service.ProductService;
import com.icet.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private  final ProductService service;

    @PostMapping("/add")
    public void addProduct(@RequestBody ProductDTO productDTO){
        service.addProduct(productDTO);
    }
    @GetMapping("/all")
     public List<ProductDTO> All(){
        return service.getAll();
     }
     @GetMapping("/find-by-id/{id}")
     public List<ProductDTO> searchById(@PathVariable Integer id){
        return  service.getById(id);
     }
     @GetMapping("/find-by-name/{name}")
     public List<ProductDTO> searchByName(@PathVariable String name){
        return service.getByName(name);
     }
}
