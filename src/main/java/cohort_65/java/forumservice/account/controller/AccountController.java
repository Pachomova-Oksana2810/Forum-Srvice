package cohort_65.java.forumservice.account.controller;

import cohort_65.java.forumservice.account.dto.RegisterUserDto;
import cohort_65.java.forumservice.account.dto.UpdateUserDto;
import cohort_65.java.forumservice.account.dto.UserDto;
import cohort_65.java.forumservice.account.service.AccountService;
import cohort_65.java.forumservice.account.model.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/register")
    public UserDto register(@RequestBody RegisterUserDto dto) {
        return accountService.register(dto);
    }

    @DeleteMapping("/user/{login}")
    public void removeUser(@PathVariable String login) {
        accountService.removeUser(login);
    }

    @GetMapping("/user/{login}")
    public UserDto getUser(@PathVariable String login) {
        return accountService.getUser(login);
    }

    @PutMapping("/user/{login}")
    public UserDto updateUser(@PathVariable String login, @RequestBody UpdateUserDto dto) {
        return accountService.updateUser(login, dto);
    }

    @PostMapping("/user/{login}/role/{role}")
    public UserDto addRole(@PathVariable String login, @PathVariable Role role) {
        return accountService.addRole(login, role);
    }

    @DeleteMapping("/user/{login}/role/{role}")
    public UserDto removeRole(@PathVariable String login, @PathVariable Role role) {
        return accountService.removeRole(login, role);
    }
}


