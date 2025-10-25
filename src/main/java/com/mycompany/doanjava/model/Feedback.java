/*
 * Click nbfs:
 * Click nbfs:
 */
package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Feedback")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int FeedbackID;

    @ManyToOne
    @JoinColumn(name = "PatientID", nullable = false)
    private Customer patient;

    private int Rating;
    private String Comment;

    @Temporal(TemporalType.TIMESTAMP)
    private Date CreatedAt;

    
    public int getFeedbackID() { return FeedbackID; }
    public void setFeedbackID(int feedbackID) { FeedbackID = feedbackID; }

    public Customer getPatient() { return patient; }
    public void setPatient(Customer patient) { this.patient = patient; }

    public int getRating() { return Rating; }
    public void setRating(int rating) { Rating = rating; }

    public String getComment() { return Comment; }
    public void setComment(String comment) { Comment = comment; }

    public Date getCreatedAt() { return CreatedAt; }
    public void setCreatedAt(Date createdAt) { CreatedAt = createdAt; }
}
