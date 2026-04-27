package com.yp.job4u.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class JobAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    @Column(columnDefinition = "BOOLEAN DEFAULT false")
    private boolean assigned;

    private Double acceptedRate;

    @Lob
    private String notes;
}
