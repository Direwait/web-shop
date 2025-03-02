
package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table(name = "product_order_comp")
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class ProductOrderComp {
    @Id
    @Column(name = "product_id")
    @Positive(message = "productId cannot be empty")
    private int productId;

    @Column(name = "order_id")
    @Positive(message = "orderId cannot be empty")
    private int orderId;

    @Column(name = "quantity")
    @Positive(message = "quantity cannot be empty")
    private int quantity;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "product_id", referencedColumnName = "product_id",insertable=false, updatable=false)
    private Product product;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id", referencedColumnName = "order_id", insertable = false, updatable = false)
    private Order order; // Связь с Order
}
