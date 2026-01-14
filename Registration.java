package com.webapp.springMVC.Test;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Registration {

    @NotBlank(message = "First Name is required")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    private String lastName;

    @NotBlank(message = "Country Name is required")
    private String country;

    @Past(message = "Date of birth must be in the past")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dob;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email format")
    private String email;

    public @NotBlank(message = "First Name is required") String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotBlank(message = "First Name is required") String firstName) {
        this.firstName = firstName;
    }

    public @NotBlank(message = "Last Name is required") String getLastName() {
        return lastName;
    }

    public void setLastName(@NotBlank(message = "Last Name is required") String lastName) {
        this.lastName = lastName;
    }

    public @NotBlank(message = "Country Name is required") String getCountry() {
        return country;
    }

    public void setCountry(@NotBlank(message = "Country Name is required") String country) {
        this.country = country;
    }

    public @Past(message = "date of birth must be in past") Date getDob() {
        return dob;
    }

    public void setDob(@Past(message = "date of birth must be in past") Date dob) {
        this.dob = dob;
    }

    public @NotBlank(message = "Email is required") @Email(message = "Invalid Email format") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email is required") @Email(message = "Invalid Email format") String email) {
        this.email = email;
    }
}
