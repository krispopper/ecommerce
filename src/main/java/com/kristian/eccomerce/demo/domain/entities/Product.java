package com.kristian.eccomerce.demo.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.kristian.eccomerce.demo.exception.InsufficientStockException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="products")
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;
    @Column(name="name",nullable = false)
    private String name;
   @Column(name ="description",nullable = false)
    private String description;
    @Column(name = "price", nullable = false, precision=10, scale=2)
    private BigDecimal price;
    @Column(name="stock",nullable = false)
    private Integer stock;

    @Column(name="created_at", updatable=false)
    @CreatedDate
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    @LastModifiedDate
    private LocalDateTime updatedAt;

    public void updateStock(Integer quantity){
        this.stock += quantity;
    }

    public void decreaseStock(Integer quantity){
        if(quantity> this.stock){
            throw new InsufficientStockException(this.id);
        }
        this.stock -= quantity;
    }

}
