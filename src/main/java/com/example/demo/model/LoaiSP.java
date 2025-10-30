package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "loaisp")
public class LoaiSP {
    @Id
    private String maloai;
    private String tenloai;
    private Short trangthai;
}