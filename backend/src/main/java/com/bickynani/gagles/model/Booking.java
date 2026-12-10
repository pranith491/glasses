package com.bickynani.gagles.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=100) private String customerName;
    @Column(nullable=false, length=20) private String phone;
    @Column(length=150) private String email;
    @Column(nullable=false, length=150) private String productName;
    @Column(nullable=false) private Integer price;
    @Column(nullable=false) private LocalDateTime createdAt;
    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); }
    public Long getId(){return id;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
    public Integer getPrice(){return price;} public void setPrice(Integer v){price=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
