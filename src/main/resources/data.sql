INSERT INTO loaisp (MALOAI, TENLOAI, TRANGTHAI) VALUES
('LSP001', 'Laptop Gaming', 1),
('LSP002', 'Laptop Văn Phòng', 1),
('LSP003', 'Laptop Đồ Họa', 1),
('LSP004', 'Laptop Mỏng Nhẹ', 1);

INSERT INTO product (MASP, TENSP, IMG, THUONGHIEU, MALOAI, SOLUONG, TRANGTHAI) VALUES
('SP001', 'Laptop MSI Gaming GE76 Raider', 'msi_ge76.webp', 'MSI', 'LSP001', 294, 1),
('SP002', 'Laptop MSI Prestige 15', 'msi_prestige15.jpg', 'MSI', 'LSP003', 291, 1),
('SP003', 'Laptop HP Pavilion Gaming', 'hp_gaming_pavilion.jpg', 'HP', 'LSP001', 285, 1),
('SP004', 'Laptop HP EliteBook 840', 'hp_elitebook840.jpg', 'HP', 'LSP002', 97, 1),
('SP005', 'Laptop ASUS ROG Strix Scar 15', 'asus_rog_scar15.jpg', 'ASUS', 'LSP001', 298, 1),
('SP006', 'Laptop ASUS ZenBook 14', 'asus_zenbook14.jpg', 'ASUS', 'LSP004', 97, 1),
('SP007', 'Laptop Dell XPS 13', 'dell_xps13.jpg', 'DELL', 'LSP004', 100, 1),
('SP008', 'Laptop Dell Inspiron 15', 'dell_inspiron15.jpg', 'DELL', 'LSP002', 300, 1),
('SP009', 'Laptop Dell G15 Gaming', 'laptop_dell_model_1.jpg', 'DELL', 'LSP001', 200, 1),
('SP010', 'Laptop ASUS VivoBook S14', 'laptop_asus_model_2.jpg', 'ASUS', 'LSP004', 200, 1);