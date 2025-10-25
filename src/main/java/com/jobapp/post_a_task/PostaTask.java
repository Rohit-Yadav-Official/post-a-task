package com.jobapp.post_a_task;


import jakarta.persistence.*;





import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.List;

@Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    @Table(name = "post_task1")
    public class PostaTask {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotNull
        @Size(min = 5, max = 100)
        private String title;

        @NotNull
        @Size(min = 20, max = 5000)
        private String description;

        @ElementCollection
        @CollectionTable(name = "post_task_keywords", joinColumns = @JoinColumn(name = "post_task_id"))
        @Column(name = "keyword")
        private List<String> keyWords;

        @Min(0)
        private int bounty;

        @Enumerated(EnumType.STRING)
        private TaskPaymentStatus taskPaymentStatus;

        @NotNull
        private String category;


        @Enumerated(EnumType.STRING)
        private Status status;

        @Column(name = "similar_to")
        private String similarTo;



        private String link;

        @NotNull
        private Long authorId;

        @NotNull
        private String author;

        @Column(name = "created_at", nullable = false, updatable = false)
        @Temporal(TemporalType.TIMESTAMP)
        @CreationTimestamp
        private Date createdAt;



        public enum Status {
            OPEN,  CLOSED
        }
        public enum TaskPaymentStatus {
            DONE,  PENDING
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public @Size(min = 5, max = 100) String getTitle() {
            return title;
        }

        public void setTitle(@Size(min = 5, max = 100) String title) {
            this.title = title;
        }

        public @Size(min = 20, max = 500) String getDescription() {
            return description;
        }

        public void setDescription(@Size(min = 20, max = 500) String description) {
            this.description = description;
        }

        public List<String> getKeyWords() {
            return keyWords;
        }

        public void setKeyWords(List<String> keyWords) {
            this.keyWords = keyWords;
        }

        @Min(0)
        public int getBounty() {
            return bounty;
        }

        public void setBounty(@Min(0) int bounty) {
            this.bounty = bounty;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public Status getStatus() {
            return status;
        }

        public void setStatus(Status status) {
            this.status = status;
        }

        public String getSimilarTo() {
            return similarTo;
        }

        public void setSimilarTo(String similarTo) {
            this.similarTo = similarTo;
        }



        public String getLink() {
            return link;
        }

        public void setLink(String link) {
            this.link = link;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public Date getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(Date createdAt) {
            this.createdAt = createdAt;
        }


        public Long getAuthorId() {
            return authorId;
        }
        public void setAuthorId(Long authorId) {
            this.authorId = authorId;
        }

        public TaskPaymentStatus getTaskPaymentStatus() {
            return taskPaymentStatus;
        }

        public void setTaskPaymentStatus(TaskPaymentStatus taskPaymentStatus) {
            this.taskPaymentStatus = taskPaymentStatus;
        }
    }


