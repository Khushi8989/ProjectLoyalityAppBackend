package com.collegites.customerservice.dto;

import com.collegites.customerservice.model.merchantEmbeded.MerchantAddress;
import com.collegites.customerservice.model.merchantEmbeded.MerchantEmail;
import com.collegites.customerservice.model.merchantEmbeded.MerchantName;
import com.collegites.customerservice.model.merchantEmbeded.MerchantPhone;
import lombok.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MerchantDTO {

    private String merchantId;
    private String role;
    private MerchantName name;
    private MerchantAddress address;
    private MerchantEmail email;
    private MerchantPhone phone;
    private List<String> currency;

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public MerchantName getName() {
        return name;
    }

    public void setName(MerchantName name) {
        this.name = name;
    }

    public MerchantAddress getAddress() {
        return address;
    }

    public void setAddress(MerchantAddress address) {
        this.address = address;
    }

    public MerchantEmail getEmail() {
        return email;
    }

    public void setEmail(MerchantEmail email) {
        this.email = email;
    }

    public MerchantPhone getPhone() {
        return phone;
    }

    public void setPhone(MerchantPhone phone) {
        this.phone = phone;
    }

    public List<String> getCurrency() {
        return currency;
    }

    public void setCurrency(List<String> currency) {
        this.currency = currency;
    }
}
