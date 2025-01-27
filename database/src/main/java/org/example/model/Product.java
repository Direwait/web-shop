package org.example.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.Positive;
import java.io.Serializable;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class Product implements Serializable {
    @Id
    @Column(name = "product_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;


    @Column(name = "category_id")
    @NotEmpty(message = "Category Id cannot be empty")
    @Positive(message = "Category Id must be a positive number")
    private int categoryId;

    @Column(name = "product_name")
    @NotEmpty(message = "product Name cannot be empty")
    private String productName;

    @Column(name = "product_price")
    @NotEmpty(message = "Client Id client cannot be empty")
    private int productPrice;

    @Column(name = "product_img")
    @NotEmpty(message = "Client Id client cannot be empty")
    private String productImg;


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id", referencedColumnName = "category_id", insertable = false, updatable = false)
    private Category category;

}
