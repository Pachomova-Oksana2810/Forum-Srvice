package cohort_65.java.forumservice.account.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserDto {
    String login;
    String password;
    String firstName;
    String lastName;
}



