package com.ecommerce.entity;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Blob;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String description;

    private BigDecimal price;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id")
    private Category category;

    private int quantity;

    private String status;

    @ManyToOne
    @JoinColumn(name = "seller_user_id")
    private User seller;

    private String image1;

    private String image2;

    private String image3;
    @Lob
    @JsonIgnore
    private Blob image1Blob;
    @Lob
    @JsonIgnore
    private Blob image2Blob;
    @Lob
    @JsonIgnore
    private Blob image3Blob;

    private LocalDateTime createdOn;

    public byte[] generateImage1() throws SQLException, IOException {
        return image1Blob.getBinaryStream().readAllBytes();
    }

    public byte[] generateImage2() throws SQLException, IOException {
        return image2Blob.getBinaryStream().readAllBytes();
    }

    public byte[] generateImage3() throws SQLException, IOException {
        return image3Blob.getBinaryStream().readAllBytes();
    }
}
