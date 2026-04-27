package com.yp.job4u.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Entity
@Data
@NoArgsConstructor
@IdClass(RatingId.class)
public class Rating {

    @Id
    @ManyToOne
    @JoinColumn(name = "for_user_id")
    private User forUser;

    @Id
    @ManyToOne
    @JoinColumn(name = "by_user_id")
    private User byUser;

    @NonNull
    private Double value;
}
