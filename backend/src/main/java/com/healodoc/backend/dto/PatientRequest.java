package com.healodoc.backend.dto;

import com.healodoc.backend.model.Gender;
import com.healodoc.backend.model.Patient;
import com.healodoc.backend.model.Role;
import com.healodoc.backend.model.User;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
public class PatientRequest {

    @NotBlank(message = "Username can not be blank")
    @Size(min = 3, message = "Username must have at least 3 characters")
    @Pattern(
            regexp = "@[a-zA-Z0-9_]+$",
            message = "Username must start with @ and contain only letters, numbers, and underscores"
    )
    private String username;

    @NotBlank(message = "Password can not be blank")
    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
    private String password;

    @NotNull(message = "Role is required")
    private Role role;

    @NotBlank(message = "Name can not be blank")
    private String fullname;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be a past date")
    private LocalDate DateOfBirth;

    @NotBlank(message = "Blood group is required")
    private String bloodGroup;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @Email(message = "Please provide a valid email address")
    @NotBlank(message = "Email can not be blank")
    private String email;

    private MultipartFile photo;

    public static User toUser(PatientRequest request){
        return new User(request.username, request.password, request.role);
    }

    public static Patient toPatient(PatientRequest request){
        Patient p = new Patient();
        p.setFullname(request.fullname);
        p.setDateOfBirth(request.DateOfBirth);
        p.setBloodGroup(request.bloodGroup);
        p.setGender(request.gender);
        p.setEmail(request.email);
        return p;
    }
}
