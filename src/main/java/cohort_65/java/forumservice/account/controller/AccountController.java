package cohort_65.java.forumservice.account.controller;

import cohort_65.java.forumservice.account.dto.RegisterUserDto;
import cohort_65.java.forumservice.account.dto.UpdateUserDto;
import cohort_65.java.forumservice.account.dto.UserDto;
import cohort_65.java.forumservice.account.service.AccountService;
import cohort_65.java.forumservice.account.model.Role;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/register")
    public UserDto register(@Valid @RequestBody RegisterUserDto dto) {
        return accountService.register(dto);
    }

    @DeleteMapping("/user/{login}")
    @PreAuthorize("hasRole('ADMIN') or authentication.name == #login")
    public void removeUser(@PathVariable String login) {
        accountService.removeUser(login);
    }

    @GetMapping("/user/{login}")
    @PreAuthorize("hasRole('ADMIN') or authentication.name == #login")
    public UserDto getUser(@PathVariable String login) {
        return accountService.getUser(login);
    }

    @PutMapping("/user/{login}")
    @PreAuthorize("hasRole('ADMIN') or authentication.name == #login")
    public UserDto updateUser(@PathVariable String login, @Valid @RequestBody UpdateUserDto dto) {
        return accountService.updateUser(login, dto);
    }

    @PutMapping("/user/{login}/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserDto addRole(@PathVariable String login, @PathVariable Role role) {
        return accountService.addRole(login, role);
    }

    @DeleteMapping("/user/{login}/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserDto removeRole(@PathVariable String login, @PathVariable Role role) {
        return accountService.removeRole(login, role);
    }

    @PutMapping("/password")
    @PreAuthorize("authentication.name == #login")
    public void updatePassword(@RequestParam String login, @RequestParam String newPassword) {
        accountService.updatePassword(login, newPassword);
    }
}


