package com.example.saiRestApi.com.service;

import com.example.saiRestApi.com.DTO.AddProductDTO;
import com.example.saiRestApi.com.DTO.ProductDTO;

import java.util.List;

public interface ProductService {

   List<ProductDTO> fetchAll() ;

    ProductDTO addProduct(AddProductDTO prodDTO);

    List<String> getCategoryList();

    List<ProductDTO> getByCategory(String category);

    ProductDTO UpdateProd(int id, AddProductDTO addProductDTO);

    boolean deleteProd(int id);

    ProductDTO getById(int id);
}
