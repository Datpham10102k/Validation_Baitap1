package org.example.validation_baitap1.model;

import jakarta.validation.constraints.*;

public class User {

    @NotBlank(message = "Firstname is required")
    @Size(min = 5, max = 45)
    private String firstname;

    @NotBlank(message = "Lastname is required")
    @Size(min = 5, max = 45)
    private String lastname;

    @Pattern(regexp = "^(0|\\+84)[0-9]{9}$", message = "Invalid phone number")
    private String phonenumber;

    @Min(value = 18, message = "Age must be >= 18")
    private int age;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email cannot be empty")
    private String email;

    public User() {}

    // Getter - Setter
    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getPhonenumber() { return phonenumber; }
    public void setPhonenumber(String phonenumber) { this.phonenumber = phonenumber; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
