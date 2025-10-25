package com.mycompany.doanjava.model;

import jakarta.persistence.*; 
import java.math.BigDecimal; 

@Entity                  
@Table(name = "Score")   
public class Score {

    @Id                  
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "ScoreID") 
    private int scoreID;

    
    
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PatientID", unique = true, nullable = false) 
    private Customer customer; 

    @Column(name = "TotalSpent", precision = 18, scale = 2) 
    private BigDecimal totalSpent; 

    @Column(name = "Points") 
    private int points;

    
    public Score() {
        
        this.totalSpent = BigDecimal.ZERO; 
        this.points = 0;
    }

    
    public int getScoreID() {
        return scoreID;
    }

    public void setScoreID(int scoreID) {
        this.scoreID = scoreID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        
        if (totalSpent != null && totalSpent.compareTo(BigDecimal.ZERO) >= 0) {
             this.totalSpent = totalSpent;
        } else {
             this.totalSpent = BigDecimal.ZERO; 
        }
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
         
        if (points >= 0) {
            this.points = points;
        } else {
            this.points = 0; 
        }
    }
}