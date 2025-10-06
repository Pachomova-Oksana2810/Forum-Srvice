package cohort_65.java.forumservice.account.service;

import cohort_65.java.forumservice.account.dto.RegisterUserDto;
import cohort_65.java.forumservice.account.dto.UpdateUserDto;
import cohort_65.java.forumservice.account.dto.UserDto;
import cohort_65.java.forumservice.account.model.Role;

public interface AccountService {
    UserDto register(RegisterUserDto dto);
    void removeUser(String login);
    UserDto getUser(String login);
    UserDto updateUser(String login, UpdateUserDto dto);
    UserDto addRole(String login, Role role);
    UserDto removeRole(String login, Role role);
    void updatePassword(String login, String newPassword);
}



