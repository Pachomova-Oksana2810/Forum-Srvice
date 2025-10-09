package cohort_65.java.forumservice.account.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

@Getter
public class RegisterUserDto {

    @NotBlank(message = "Login must not be blank")
    @Email(message = "Login must be valid email")
    String login;

    @Length(min = 8, message = "Password must be at least 8 characters long")
    @NotBlank(message = "Password must not be blank")
    String password;
    
    @NotBlank(message = "First name must not be blank")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    String firstName;
    
    @NotBlank(message = "Last name must not be blank")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    String lastName;
}


