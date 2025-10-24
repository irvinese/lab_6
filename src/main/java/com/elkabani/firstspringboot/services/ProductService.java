package com.elkabani.firstspringboot.services;

import com.elkabani.firstspringboot.Dto.ProductDto;
import com.elkabani.firstspringboot.entities.Product;
import com.elkabani.firstspringboot.mapper.ProductMapper;
import com.elkabani.firstspringboot.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    public List<ProductDto> getAllProducts(Integer categoryId) {
        List<Product> products;

        if (categoryId != null) {
            products = productRepository.findByCategoryId(categoryId);
        } else {
            products = productRepository.findAll();
        }

        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    public ProductDto getProductById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if(product.isPresent()) {
            return productMapper.toDto(product.get());
        }else{
            return null;
        }
    }

    public ProductDto createProduct(ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    public ProductDto updateProduct(Long id, ProductDto productDto) {
             Optional<Product> existingProductOptional = productRepository.findById(id);
             if (existingProductOptional.isEmpty()) {
            return null;
        }
             Product existingProduct = existingProductOptional.get();
             productMapper.update(productDto, existingProduct);
             Product savedProduct = productRepository.save(existingProduct);
             return productMapper.toDto(savedProduct);
    }

    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}