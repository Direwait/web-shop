

package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;


@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table(name = "transactions")

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
@Setter
@Getter
public class Transaction implements Serializable {
    @Id
    @Column(name = "transaction_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionId;

    @Column(name = "order_id")
    @NotEmpty(message = "orderId cannot be empty")
    private int orderId;

    @Column(name = "transaction_date")
    @NotEmpty(message = "transactionDate cannot be empty")
    private Date transactionDate;

    @Column(name = "transaction_amount")
    @NotEmpty(message = "transactionAmount cannot be empty")
    private int transactionAmount;

    @Column(name = "transaction_points")
    @NotEmpty(message = "transactionPoints cannot be empty")
    private int transactionPoints;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id", referencedColumnName = "order_id")
    private List<Order> orders;
}
