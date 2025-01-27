package org.example.model;


import jakarta.persistence.*;

import lombok.*;

import java.io.Serializable;
import java.sql.Date;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.Positive;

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
    @NotEmpty(message = "Client Id cannot be empty")
    @Positive(message = "Client Id must be a positive number")
    private int clientId;

    @Column(name = "feedback_comment")
    @NotEmpty(message = "FeedbackComment cannot be empty")
    private String feedbackComment;

    @Column(name = "feedback_date")
    @NotEmpty(message = "FeedbackDate cannot be empty")
    private Date feedbackDate;

    @Column(name = "feedback_rating")
    @NotEmpty(message = "Client Id client cannot be empty")
    private int feedbackRating;
}
