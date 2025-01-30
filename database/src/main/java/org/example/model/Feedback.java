package org.example.model;


import jakarta.persistence.*;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.io.Serializable;
import java.sql.Date;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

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
public class Feedback implements Serializable {
    @Id
    @Column(name = "feedback_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int feedbackId;

    @Column(name = "client_id")
    @Positive(message = "Client Id must be a positive number")
    private int clientId;

    @Column(name = "feedback_comment")
    @NotEmpty(message = "FeedbackComment cannot be empty")
    private String feedbackComment;

    @Column(name = "feedback_date")
    @Future(message = "Date cannot be future")
    private Date feedbackDate;

    @Column(name = "feedback_rating")
    @Positive(message = "Client Id client cannot be empty")
    private int feedbackRating;
}
