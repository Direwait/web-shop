package org.example.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Feedback implements Serializable {
    @Id
    @Column(name = "feedback_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int feedbackId;
    @Column(name = "client_id")
    private int clientId;
    @Column(name = "feedback_comment")
    private String feedbackComment;
    @Column(name = "feedback_date")
    private Date feedbackDate;
    @Column(name = "feedback_rating")
    private int feedbackRating;
}
