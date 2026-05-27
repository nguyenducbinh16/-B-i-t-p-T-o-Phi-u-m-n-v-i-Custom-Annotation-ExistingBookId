package com.recruitpro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "borrows")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String username;

    @Column(name = "book_id", nullable = false)
    private Long bookId;

    @Column(name = "borrow_date")
    private LocalDateTime borrowDate;

    @PrePersist
    protected void onCreate() {
        borrowDate = LocalDateTime.now();
    }
}