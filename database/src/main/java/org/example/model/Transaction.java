

package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;


@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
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
    private int orderId;
    @Column(name = "transaction_date")
    private Date transactionDate;
    @Column(name = "transaction_amount")
    private int transactionAmount;
    @Column(name = "transaction_points")
    private int transactionPoints;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id", referencedColumnName = "order_id")
    private List<Order> orders;
}
