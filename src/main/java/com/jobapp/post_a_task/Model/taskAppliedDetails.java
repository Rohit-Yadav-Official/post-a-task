package com.jobapp.post_a_task.Model;

import jakarta.persistence.*;

import java.util.Date;


@Entity
@Table(name="taskAppliedDetails1")
public class taskAppliedDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Long taskId;
    Long authorId;
    Long userId;

    String userEmail;
    String submissionURL;
    String submissionDescription;


   private  String profileURL;

    @Enumerated(EnumType.STRING)
   private Status reviewDetails;



    @Temporal(TemporalType.DATE)
    private Date applicationDate;


   private enum Status{
        Unreviewed, Reviewed ,Shortlisted ,Spam
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Date applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getSubmissionURL() {
        return submissionURL;
    }

    public void setSubmissionURL(String submissionURL) {
        this.submissionURL = submissionURL;
    }

    public String getSubmissionDescription() {
        return submissionDescription;
    }

    public void setSubmissionDescription(String submissionDescription) {
        this.submissionDescription = submissionDescription;
    }

    public String getProfileURL() {
        return profileURL;
    }

    public void setProfileURL(String profileURL) {
        this.profileURL = profileURL;
    }

    public Status getReviewDetails() {
        return reviewDetails;
    }

    public void setReviewDetails(Status reviewDetails) {
        this.reviewDetails = reviewDetails;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
}
