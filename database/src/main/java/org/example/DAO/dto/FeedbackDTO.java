package org.example.DAO.dto;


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

    private int clientId;

    private String feedbackComment;

    private Date feedbackDate;

    private int feedbackRating;
}
