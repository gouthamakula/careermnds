package com.lms.careermnds.product;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name="product_type", nullable = false)
    private ProductType productType;

    public enum ProductType {
        COURSE,
        DOC,
        AUDIO,
        VIDEO,
        BUNDLE
    }

    @Column(name="created_by")
    private Long createdBy;

    @Column(name="picture_url")
    private String pictureUrl;

    @Column(name="title", length=40, nullable=false, unique = true)
    private String title;

    @Column(name = "description", length=500)
    private String description;

    @Column(name = "is_deleted")
    private Boolean isDeleted;

    @Enumerated(EnumType.STRING)
    @Column(name="status", nullable = false)
    private Status status = Status.ACTIVE;

    public enum Status {
        ACTIVE,
        INACTIVE
    }
}
