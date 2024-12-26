package org.example.model;


import java.sql.Date;

public class Feedback {
    private int feedbackId;
    private int clientId;
    private String feedbackComment;
    private Date feedbackDate;
    private int feedbackRating;

    public Feedback() {
    }

    public Feedback(int feedbackId, int feedbackClientId, String feedbackComment, int feedbackRating, Date feedbackDate) {
        this.feedbackId = feedbackId;
        this.clientId = feedbackClientId;
        this.feedbackComment = feedbackComment;
        this.feedbackRating = feedbackRating;
        this.feedbackDate = feedbackDate;
    }

    public int getFeedbackRating() {
        return feedbackRating;
    }

    public void setFeedbackRating(int feedbackRating) {
        this.feedbackRating = feedbackRating;
    }

    public int getFeedbackId() {
        return this.feedbackId;
    }

    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
    }

    public int getClientId() {
        return this.clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getFeedbackComment() {
        return this.feedbackComment;
    }

    public void setFeedbackComment(String feedbackComment) {
        this.feedbackComment = feedbackComment;
    }

    public Date getFeedbackDate() {
        return this.feedbackDate;
    }

    public void setFeedbackDate(Date feedbackDate) {
        this.feedbackDate = feedbackDate;
    }
}
