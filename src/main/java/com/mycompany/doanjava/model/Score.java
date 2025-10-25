package com.mycompany.doanjava.model;

import jakarta.persistence.*; // Import Jakarta Persistence APIs
import java.math.BigDecimal; // Import BigDecimal for TotalSpent

@Entity                  // Đánh dấu đây là một JPA entity
@Table(name = "Score")   // Ánh xạ tới bảng "Score"
public class Score {

    @Id                  // Đánh dấu đây là khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Cấu hình tự tăng
    @Column(name = "ScoreID") // Ánh xạ tới cột ScoreID
    private int scoreID;

    // Sử dụng @OneToOne vì PatientID là UNIQUE trong bảng Score
    // mappedBy không cần thiết nếu Customer không có tham chiếu ngược lại Score
    // FetchType.LAZY để tối ưu hiệu năng
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PatientID", unique = true, nullable = false) // Ánh xạ tới cột khóa ngoại PatientID
    private Customer customer; // Tham chiếu đến đối tượng Customer

    @Column(name = "TotalSpent", precision = 18, scale = 2) // Ánh xạ tới TotalSpent, chỉ rõ độ chính xác
    private BigDecimal totalSpent; // Dùng BigDecimal cho tiền tệ

    @Column(name = "Points") // Ánh xạ tới Points
    private int points;

    // --- Constructors (Tùy chọn nhưng nên có) ---
    public Score() {
        // Constructor mặc định cần bởi JPA
        this.totalSpent = BigDecimal.ZERO; // Khởi tạo giá trị mặc định
        this.points = 0;
    }

    // --- Getters and Setters ---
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
        // Optional validation
        if (totalSpent != null && totalSpent.compareTo(BigDecimal.ZERO) >= 0) {
             this.totalSpent = totalSpent;
        } else {
             this.totalSpent = BigDecimal.ZERO; // Hoặc ném lỗi nếu muốn
        }
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
         // Optional validation
        if (points >= 0) {
            this.points = points;
        } else {
            this.points = 0; // Hoặc ném lỗi
        }
    }
}