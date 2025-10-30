package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "product")
public class Product {
    @Id
    private String masp;
    private String tensp;
    private String img;
    private String thuonghieu;
    private String maloai;
    private Integer soluong;
    private Short trangthai;
}