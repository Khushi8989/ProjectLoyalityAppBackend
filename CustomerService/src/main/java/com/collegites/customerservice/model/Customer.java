package com.collegites.customerservice.model;

import com.collegites.customerservice.model.embedded.Address;
import com.collegites.customerservice.model.embedded.Email;
import com.collegites.customerservice.model.embedded.Name;
import com.collegites.customerservice.model.embedded.Phone;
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
        @Column(name = "customer_id", unique = true, nullable = false,updatable = false,  columnDefinition = "BINARY(16)")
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

        public UUID getCustomerId() {
                return customerId;
        }

        public void setCustomerId(UUID customerId) {
                this.customerId = customerId;
        }

        public UUID getMerchantId() {
                return merchantId;
        }

        public void setMerchantId(UUID merchantId) {
                this.merchantId = merchantId;
        }

        public Name getName() {
                return name;
        }

        public void setName(Name name) {
                this.name = name;
        }

        public Address getAddress() {
                return address;
        }

        public void setAddress(Address address) {
                this.address = address;
        }

        public Email getEmail() {
                return email;
        }

        public void setEmail(Email email) {
                this.email = email;
        }

        public Phone getPhone() {
                return phone;
        }

        public void setPhone(Phone phone) {
                this.phone = phone;
        }
}




