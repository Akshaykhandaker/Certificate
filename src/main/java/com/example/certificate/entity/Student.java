package com.example.certificate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "course", nullable = false)
    private String course;

    @Column(name = "issuer", nullable = false)
    private String issuer;

    @Column(name = "issue_date", nullable = false)
    private String issueDate;


//    public Student(String id, String name, String course, String issuer, String issueDate) {
//        this.id = id;
//        this.name = name;
//        this.course = course;
//        this.issuer = issuer;
//        this.issueDate = issueDate;
//    }

}
