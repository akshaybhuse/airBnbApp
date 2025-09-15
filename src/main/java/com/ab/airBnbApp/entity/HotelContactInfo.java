package com.ab.airBnbApp.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Setter
@Getter
public class HotelContactInfo {

    private String address;
    private String phoneNumber;
    private String email;
    private String location;
}
