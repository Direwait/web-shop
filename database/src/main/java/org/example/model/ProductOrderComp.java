
package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.List;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "product_order_comp")
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ProductOrderComp {
    @Id
    @Column(name = "product_id")
    private int productId;
    @Column(name = "order_id")
    private int orderId;
    @Column(name = "quantity")
    private int quantity;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "product_id", referencedColumnName = "product_id",insertable=false, updatable=false)
    private Product product;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "orders",
            joinColumns = @JoinColumn(name = "order_id",insertable=false, updatable=false),
            inverseJoinColumns = @JoinColumn(name = "order_id",insertable=false, updatable=false)
    )
    private List<Order> orders;
}
