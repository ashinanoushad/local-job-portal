package com.yp.job4u.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Formula;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.Objects;
import java.util.Set;

@Entity
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "employer_id")
    private Employer employer;

//    @OneToMany(mappedBy = "job", fetch = FetchType.EAGER)
//    private Set<JobAssignment> jobAssignments;

    private String title;

    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    private Double minRate;

    private Double maxRate;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Formula(value = "(SELECT MAX(ja.assigned) from job_assignment ja where ja.job_id = id)")
    private Boolean isAssigned;

    @Transient
    private Boolean isAssignedToMe;

//    @Transient
//    public Employee getAssignee() {
//        for(JobAssignment assignment: jobAssignments) {
//            if(assignment.isAssigned())
//                return assignment.getEmployee();
//        }
//
//        return null;
//    }

    @Transient
    public String getRate(){
        if(currency != null)
            if(Objects.equals(minRate, maxRate))
                return  String.format("%s %.2f", currency.getCode(), minRate);
            else
                if(maxRate != null)
                    return String.format("%s %.2f - %.2f", currency.getCode(), minRate, maxRate);
                else
                    return String.format("%s %.2f", currency.getCode(), minRate);
        else
            if(Objects.equals(minRate, maxRate))
                return  String.format("%.2f", minRate);
            else
                return String.format("%.2f - %.2f", minRate, maxRate);
    }

}
