
package org.example.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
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
    @NotNull(message = "Cart ID cannot be empty")
    private int cartId;

    @Column(name = "product_id")
    @NotNull(message = "Product ID cannot be empty")
    private int productId;

    @Column(name = "cart_item_quantity")
    @NotNull(message = "cartItemQuantity cannot be empty")
    @Positive(message = "cartItemQuantity must be a positive number")
    private int cartItemQuantity;
}
