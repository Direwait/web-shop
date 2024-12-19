package model;

public class Feedback {
    private int feedbackId;
    private int clientId;
    private String feedbackComment;
    private String feedbackDate;
    private int feedbackRating;

    public Feedback() {
    }

    public Feedback(int feedbackId, int feedbackClientId, String feedbackComment, String feedbackDate, int feedbackRating) {
        this.feedbackId = feedbackId;
        this.clientId = feedbackClientId;
        this.feedbackComment = feedbackComment;
        this.feedbackRating = feedbackRating;
        this.feedbackDate = feedbackDate;
    }

    public Feedback(int feedbackId, int feedbackRating, int clientId, String feedbackComment, String feedbackDate) {
        this.feedbackId = feedbackId;
        this.feedbackRating = feedbackRating;
        this.clientId = clientId;
        this.feedbackComment = feedbackComment;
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

    public String getFeedbackDate() {
        return this.feedbackDate;
    }

    public void setFeedbackDate(String feedbackDate) {
        this.feedbackDate = feedbackDate;
    }
}
