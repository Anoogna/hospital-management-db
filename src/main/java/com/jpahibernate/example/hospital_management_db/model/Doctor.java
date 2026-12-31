package com.jpahibernate.example.hospital_management_db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CollectionId;

//represents that this is a model class, convert entity -> create table in the database
//table name == class name
@Entity
@Table(name = "doctor") // change the table name, default table name -> class name
@Data // automatically add getter and setter internally

@AllArgsConstructor // parameterized constructor
@NoArgsConstructor // default constructor

public class Doctor {
    @Id // It is the primary key of the table - it will be unique and it is not null
    @Column(name = "id", nullable = false) // nullable -> not contain null values
    private int id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "dob", nullable = false)
    private String dob;

    @Column(name = "email", nullable = false, unique = true) // email should be unique
    private String email;

    @Column(name = "specialization", nullable = false)
    private String specialization;

    @Column(name = "mobile", nullable = false, unique = true)
    private String mobile;

}
