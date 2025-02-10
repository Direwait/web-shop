

package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.sql.Date;



@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table(name = "transactions")

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
public class Transaction implements Serializable {
    @Id
    @Column(name = "transaction_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionId;

    @Column(name = "order_id")
    @NotBlank(message = "orderId cannot be empty")
    private int orderId;

    @Column(name = "transaction_date")
    @NotBlank(message = "transactionDate cannot be empty")
    private Date transactionDate;

    @Column(name = "transaction_amount")
    @NotBlank(message = "transactionAmount cannot be empty")
    private int transactionAmount;

    @Column(name = "transaction_points")
    @NotBlank(message = "transactionPoints cannot be empty")
    private int transactionPoints;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false, insertable = false, updatable = false)
    private Order order; // Связь с заказом

}
