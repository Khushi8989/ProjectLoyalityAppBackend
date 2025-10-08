package com.collegites.customerservice.model.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Phone {

    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid primary phone number")
    @Column(name = "primary_number", nullable = false, unique = true)
    private String primaryNumber;


    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid secondary phone number")
    @Column(name = "secondary_number", unique = true)
    private String secondaryNumber;

    public String getPrimaryNumber() {
        return primaryNumber;
    }

    public void setPrimaryNumber(String primaryNumber) {
        this.primaryNumber = primaryNumber;
    }

    public String getSecondaryNumber() {
        return secondaryNumber;
    }

    public void setSecondaryNumber(String secondaryNumber) {
        this.secondaryNumber = secondaryNumber;
    }
}
