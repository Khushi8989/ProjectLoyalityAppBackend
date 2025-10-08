package com.loyalty.app.model.embedded;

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
    private String primaryPhone;


    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid secondary phone number")
    @Column(name = "primary_number", unique = true)
    private String secondaryPhone;
}
