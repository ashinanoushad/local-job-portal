package com.yp.job4u.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
public class RatingId implements Serializable {

    private User forUser;

    private User byUser;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        RatingId ratingId = (RatingId) o;
        return forUser.equals(ratingId.forUser) &&
                byUser.equals(ratingId.byUser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(forUser, byUser);
    }


}
