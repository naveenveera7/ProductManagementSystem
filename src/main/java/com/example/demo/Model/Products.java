package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String brand;
    private double price;
    private String description;


    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] imageData;

    private String imageName;
    private String imageType;
}
