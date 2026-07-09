package co.istad.ecommerce.features.auth.dto;

import lombok.Getter;

@Getter
public enum GenderOptions {
    MALE("Male"),
    FEMALE("Female"),
    OTHER("Other");

    private final String gender;

    GenderOptions(String gender) {
        this.gender = gender;
    }
}
