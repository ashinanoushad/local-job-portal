package com.yp.job4u.model;

public enum Currency {
    USD("$"),
    INR("₹"),
    EUR("€")
    ;

    private String code;

    Currency(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
