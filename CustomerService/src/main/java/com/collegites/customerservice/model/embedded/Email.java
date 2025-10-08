package com.collegites.customerservice.model.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Email {

    @Column(name = "primary_email", nullable = false, unique = true)
    @jakarta.validation.constraints.Email
    @NotBlank
    private String primaryEmail;

    @Column(name = "secondary_email", unique = true)
    @jakarta.validation.constraints.Email
    private String secondaryEmail;

    public String getPrimaryEmail() {
        return primaryEmail;
    }

    public void setPrimaryEmail(String primaryEmail) {
        this.primaryEmail = primaryEmail;
    }

    public String getSecondaryEmail() {
        return secondaryEmail;
    }

    public void setSecondaryEmail(String secondaryEmail) {
        this.secondaryEmail = secondaryEmail;
    }
}
