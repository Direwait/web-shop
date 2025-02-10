package org.example.DAO.dto;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class FeedbackDTO {
    private int feedbackId;

    @Positive(message = "Client Id must be a positive number")
    private int clientId;

    @NotEmpty(message = "FeedbackComment cannot be empty")
    private String feedbackComment;

    @Future(message = "Date cannot be future")
    private Date feedbackDate;

    @Positive(message = "Client Id client cannot be empty")
    private int feedbackRating;
}
