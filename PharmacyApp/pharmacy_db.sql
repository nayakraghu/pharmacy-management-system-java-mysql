CREATE DATABASE IF NOT EXISTS pharmacy_db; USE pharmacy_db;
CREATE TABLE IF NOT EXISTS users(id INT AUTO_INCREMENT PRIMARY KEY,username VARCHAR(50),password VARCHAR(50));
INSERT INTO users(username,password) VALUES('admin','admin123');
CREATE TABLE IF NOT EXISTS medicines(id INT AUTO_INCREMENT PRIMARY KEY,name VARCHAR(100),manufacturer VARCHAR(100),category VARCHAR(100),price DOUBLE,quantity INT,expiry_date DATE);
INSERT INTO medicines(name,manufacturer,category,price,quantity,expiry_date) VALUES('Paracetamol','Sun Pharma','Painkiller',15.00,100,'2025-12-01'),('Amoxicillin','Cipla','Antibiotic',45.00,50,'2025-06-15'),('Cetirizine','Mankind','Antiallergic',25.00,0,'2024-11-30'),('Metformin','Dr Reddys','Diabetes',30.00,75,'2026-01-10');
