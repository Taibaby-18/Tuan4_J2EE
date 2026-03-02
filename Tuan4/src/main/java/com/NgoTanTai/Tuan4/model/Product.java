package com.NgoTanTai.Tuan4.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String image;
    private Long price;

    // Quan hệ Nhiều-1 với Category (Khóa ngoại category_id)
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}