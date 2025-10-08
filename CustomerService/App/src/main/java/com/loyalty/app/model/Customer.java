package com.loyalty.app.model;

import com.loyalty.app.model.embedded.Address;
import com.loyalty.app.model.embedded.Email;
import com.loyalty.app.model.embedded.Name;
import com.loyalty.app.model.embedded.Phone;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

        @Id
//        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "customer_id", unique = true, nullable = false,  columnDefinition = "BINARY(16)")
        private UUID customerId;

        @PrePersist
        public void generateCustomerId(){
                if(customerId==null){
                        customerId=UUID.randomUUID();
                }
        }

        @Column(name = "merchant_id", nullable = false)
        private UUID merchantId;


        @Embedded
        @Valid
        private Name name;

        @Embedded
        @Valid
        private Address address;

        @Embedded
        @Valid
        private Email email;

        @Embedded
        @Valid
        private Phone phone;


    }




