package com.example.demo.Controller;

import com.example.demo.Model.Products;
import com.example.demo.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String get(){
        return "HELLO USER WELCOME TO MY STORE";
    }


    @GetMapping("/AllProducts")
    public ResponseEntity<List<Products> >getAll(){
        return new ResponseEntity<>(service.getProducts(),HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        if (service.getByID(id) != null) {
            return ResponseEntity.ok(service.getByID(id));
        } else {
            return ResponseEntity.ofNullable("No Product Found");
        }
    }
    @GetMapping("/productName/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        if (service.getByName(name) != null) {
            return ResponseEntity.ok().body(service.getByName(name));
        } else {
            return ResponseEntity.ofNullable("No Product Found");
        }
    }
    @GetMapping("/productImage/{id}")
    public ResponseEntity<?> getImageById(@PathVariable Long id){
        Products product1=service.getByID(id);
        byte[] imageFile=product1.getImageData();
        if (imageFile != null) {
            return ResponseEntity.ok()
                    .contentType(MediaType.valueOf(product1.getImageType()))
                    .body(imageFile);
        }else {
            return ResponseEntity.ofNullable("No Product Found");
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Products> addProduct(@RequestBody Products product){
        return new ResponseEntity<>(service.addProduct(product),HttpStatus.CREATED);
    }
    @PostMapping("/addImage")
    public ResponseEntity<Products> addProductImage(@RequestPart Products product, @RequestPart MultipartFile imageFile){
        return new ResponseEntity<>(service.addProductImage(product,imageFile),HttpStatus.CREATED);
    }
    @PostMapping("/addAll")
    public ResponseEntity<List<Products>> addAllProduct(@RequestBody List<Products> products){
        return new ResponseEntity<>(service.addAllProduct(products),HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Products> updateProduct(@PathVariable Long id, @RequestBody Products product){
        return new ResponseEntity<>(service.updateProduct(id,product),HttpStatus.OK);
    }
    @PutMapping("/updateImage/{id}")
    public ResponseEntity<Products> updateProductWithImage(@PathVariable Long id, @RequestPart Products product,@RequestPart MultipartFile imageFile){
        return new ResponseEntity<>(service.updateProductWithImage(id,product,imageFile),HttpStatus.OK);
    }
    @PutMapping("/updateOnlyImage/{id}")
    public ResponseEntity<Products> updateImage(@PathVariable Long id,@RequestPart MultipartFile imageFile){
        return new ResponseEntity<>(service.updateImage(id,imageFile),HttpStatus.OK);
    }
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<String> removeProduct(@PathVariable Long id){
        return new ResponseEntity<>(service.removeProduct(id),HttpStatus.OK);
    }
}
