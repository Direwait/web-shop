
package org.example.model;

import jakarta.persistence.*;

import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.validator.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.io.Serializable;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table(name = "cart_item")
@Entity



@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class CartItem implements Serializable {
    @Id
    @Column(name = "cart_item_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cartItemId;

    @Column(name = "cart_id")

    @NotEmpty(message = "Cart ID cannot be empty")
    @Positive(message = "Cart ID must be a positive number")
    private int cartId;

    @NotEmpty(message = "Product ID cannot be empty")
    @Positive(message = "Product ID must be a positive number")
    @Column(name = "product_id")
    private int productId;

    @Column(name = "cart_item_quantity")
    @NotEmpty(message = "cartItemQuantity cannot be empty")
    @Positive(message = "cartItemQuantity must be a positive number")
    private int cartItemQuantity;
}
