package com.example.saiRestApi.com.service.implementations;

import com.example.saiRestApi.com.DTO.AddProductDTO;
import com.example.saiRestApi.com.DTO.ProductDTO;
import com.example.saiRestApi.com.entity.Product;
import com.example.saiRestApi.com.exceptions.InvalidCategoryException;
import com.example.saiRestApi.com.exceptions.ProductNotFoundException;
import com.example.saiRestApi.com.respository.ProductRepo;
import com.example.saiRestApi.com.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicesImplementation implements ProductService {
    private final ProductRepo prodRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<ProductDTO> fetchAll() {
        List<Product> prod= prodRepo.findAll();
        return prod.stream()
                .map(product ->new ProductDTO(product.getId(), product.getCategory(), product.getName(), product.getPrice()))
                .toList();
    }

    @Override
    public ProductDTO addProduct(AddProductDTO prodDTO) {
        Product prod= modelMapper.map(prodDTO,Product.class);
        Product newProd= prodRepo.save(prod);
        return modelMapper.map(newProd, ProductDTO.class);
    }

    @Override
    public List<String> getCategoryList() {
        List<Product> products=prodRepo.findAll();
        return products
                .stream()
                .map(Product::getCategory)
                .distinct()
                .toList();
    }

    @Override
    public List<ProductDTO> getByCategory(String category) {
        List<Product> products=prodRepo.findAll();
        List<ProductDTO> newProduct=products
                                   .stream()
                                    .filter(p->p.getCategory().equalsIgnoreCase(category))
                                    .map(p->new ProductDTO(p.getId(), p.getCategory(), p.getName(),p.getPrice()))
                                    .toList();
        if(newProduct.isEmpty()){
            throw new InvalidCategoryException("Invalid Category!!!!!");
        }
        return newProduct;
    }

    @Override
    public ProductDTO UpdateProd(int id, AddProductDTO addProductDTO) {
       Product product=prodRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Product with specific ID not found!!"));
        modelMapper.map(addProductDTO,product);
        prodRepo.save(product);
        return modelMapper.map(product,ProductDTO.class);
    }

    @Override
    public boolean deleteProd(int id) {
       if(prodRepo.existsById(id)){
           prodRepo.deleteById(id);
           return true;
       }
       return false;
    }

    @Override
    public ProductDTO getById(int id) {
        Product prod= prodRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found!!!"));
        return modelMapper.map(prod,ProductDTO.class);
    }
}
