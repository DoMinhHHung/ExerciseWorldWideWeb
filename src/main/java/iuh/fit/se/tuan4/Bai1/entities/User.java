package iuh.fit.se.tuan4.Bai1.entities;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private int id;
    @NotNull(message = "First name must be not null")
    private String fName;
    @NotNull(message = "Last name must be not null")
    private String lName;
    @NotEmpty(message = "Name must be not empty")
    @Email(message = "Email should be valid")
    private String email;
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
    private String dob;
    private String gender;
}
