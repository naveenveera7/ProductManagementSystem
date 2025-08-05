package com.example.demo.Repository;
import com.example.demo.Model.Products;
import com.example.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Products,Long> {
    Products findByName(String name);

}


