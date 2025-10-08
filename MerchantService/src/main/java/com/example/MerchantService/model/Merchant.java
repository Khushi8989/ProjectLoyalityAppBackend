package com.example.MerchantService.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "merchants")
public class Merchant {

    @Id
    @Column(name = "merchant_id", columnDefinition = "BINARY(16)")
    private UUID merchantId;

    @PrePersist
    public void setPrimaryKey(){
        if(merchantId==null){
            merchantId=UUID.randomUUID();
        }
    }

    @Column(name = "role")
    private String role;

    @Embedded
    private MerchantName name;

    @Embedded
    private MerchantAddress address;

    @Embedded
    private MerchantEmail email;

    @Embedded
    private MerchantPhone phone;

    public UUID getMerchantId() {
        return merchantId;
    }

    public String getRole() {
        return role;
    }

    public MerchantName getName() {
        return name;
    }

    public MerchantAddress getAddress() {
        return address;
    }

    public MerchantEmail getEmail() {
        return email;
    }

    public MerchantPhone getPhone() {
        return phone;
    }

    public void setMerchantId(UUID merchantId) {
        this.merchantId = merchantId;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setName(MerchantName name) {
        this.name = name;
    }

    public void setAddress(MerchantAddress address) {
        this.address = address;
    }

    public void setEmail(MerchantEmail email) {
        this.email = email;
    }

    public void setPhone(MerchantPhone phone) {
        this.phone = phone;
    }

}
