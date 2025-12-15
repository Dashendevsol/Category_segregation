package com.example.saiRestApi.com.controller;

import com.example.saiRestApi.com.DTO.AddProductDTO;
import com.example.saiRestApi.com.DTO.ProductDTO;
import com.example.saiRestApi.com.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/Product")
public class ReqController {

    @Autowired
    ProductService prodService;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(prodService.fetchAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable int id){
        return ResponseEntity.ok(prodService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ProductDTO> insertProduct(@RequestBody AddProductDTO prodDTO) {
        ProductDTO p = prodService.addProduct(prodDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(p);
    }

    @GetMapping("/CategoryList")
    public ResponseEntity<List<String>> findUniqueCategory() {
        return ResponseEntity.ok(prodService.getCategoryList());
    }

    @GetMapping("/Category/{category}")
    public ResponseEntity<List<ProductDTO>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(prodService.getByCategory(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> editById(@PathVariable int id,
                                               @RequestBody AddProductDTO addProductDTO) {
        return ResponseEntity.ok(prodService.UpdateProd(id, addProductDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProd(@PathVariable int id) {
        if (prodService.deleteProd(id)) {
            return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully!!");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Failed to remove product!!");
    }
}