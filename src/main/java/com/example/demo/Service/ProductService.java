package com.example.demo.Service;

import com.example.demo.Model.Products;
import com.example.demo.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;



    public List<Products> getProducts() {
        return repo.findAll();
    }

    public Products getByID(Long id) {
        return repo.findById(id).orElse(null);
    }


    public Products addProduct(Products product) {
        return repo.save(product);
    }

    public List<Products> addAllProduct(List<Products> products) {
        return repo.saveAll(products);
    }

    public Products addProductImage(Products product, MultipartFile imageFile) {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        try {
            product.setImageData(imageFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return repo.save(product);
    }


    public Products updateProduct(Long id,Products product) {
        Products product1=getByID(id);
        product1.setBrand(product.getBrand());
        product1.setName(product.getName());
        product1.setPrice(product.getPrice());
        return repo.save(product1);
    }

    public Products updateProductWithImage(Long id, Products product, MultipartFile imageFile) {
        Products product1=getByID(id);
        product1.setBrand(product.getBrand());
        product1.setName(product.getName());
        product1.setPrice(product.getPrice());
        product1.setImageType(imageFile.getContentType());
        product1.setImageName(imageFile.getOriginalFilename());
        try {
            product1.setImageData(imageFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return repo.save(product1);
    }
    public Products updateImage(Long id, MultipartFile imageFile) {
        Products product1=getByID(id);
        product1.setImageType(imageFile.getContentType());
        product1.setImageName(imageFile.getOriginalFilename());
        try {
            product1.setImageData(imageFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return repo.save(product1);
    }

    public String removeProduct(Long id) {
        repo.deleteById(id);
        return "Product deleted SuccessFully";
    }

    @Transactional(readOnly = true)
    public Products getByName(String name) {
        return repo.findByName(name);
    }
}
