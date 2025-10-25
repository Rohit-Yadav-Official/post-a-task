package com.jobapp.post_a_task.DTO;

import com.jobapp.post_a_task.Model.UserDetails;
import com.jobapp.post_a_task.PostaTask;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.Date;
import java.util.List;

public class BoutntyWithAuthorDTO {






        private Long id;


        private String title;


        private String description;


        private List<String> keyWords;

        private int bounty;




        private String category;


     private PostaTask.Status status;

        private String similarTo;



        private String link;

        private Long authorId;


        private String author;
        private String authoremail;
        private String authorLogo;
        private String authorusername;

        private Date createdAt;

       private List<UserDetails> applicants;


        public enum Status {
            OPEN,  CLOSED
        }
        public enum TaskPaymentStatus {
            DONE,  PENDING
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

    public PostaTask.Status getStatus() {
        return status;
    }

    public void setStatus(PostaTask.Status status) {
        this.status = status;
    }

        public String getSimilarTo() {
            return similarTo;
        }

        public void setSimilarTo(String similarTo) {
            this.similarTo = similarTo;
        }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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


    public String getAuthoremail() {
        return authoremail;
    }

    public void setAuthoremail(String authoremail) {
        this.authoremail = authoremail;
    }

    public String getAuthorLogo() {
        return authorLogo;
    }

    public void setAuthorLogo(String authorLogo) {
        this.authorLogo = authorLogo;
    }

    public String getAuthorusername() {
        return authorusername;
    }

    public void setAuthorusername(String authorusername) {
        this.authorusername = authorusername;
    }

    public List<UserDetails> getApplicants() {
        return applicants;
    }

    public void setApplicants(List<UserDetails> applicants) {
        this.applicants = applicants;
    }


}









