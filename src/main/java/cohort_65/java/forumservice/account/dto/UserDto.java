package cohort_65.java.forumservice.account.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Set;
import cohort_65.java.forumservice.account.model.Role;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    String login;
    String firstName;
    String lastName;
    Set<Role> roles;
}


