package com.collegites.customerservice.model.merchantEmbeded;

import jakarta.persistence.Embeddable;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Embeddable
public class MerchantAddress {

    private String firstLane;
    private String secondLane;
    private String city;
    private String state;
    private String country;
    private Integer pincode;

    public String getFirstLane() {
        return firstLane;
    }

    public void setFirstLane(String firstLane) {
        this.firstLane = firstLane;
    }

    public String getSecondLane() {
        return secondLane;
    }

    public void setSecondLane(String secondLane) {
        this.secondLane = secondLane;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Integer getPincode() {
        return pincode;
    }

    public void setPincode(Integer pincode) {
        this.pincode = pincode;
    }
}
