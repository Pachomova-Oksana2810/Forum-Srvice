package cohort_65.java.forumservice.account.service;

import cohort_65.java.forumservice.account.dao.UserRepository;
import cohort_65.java.forumservice.account.dto.RegisterUserDto;
import cohort_65.java.forumservice.account.dto.UpdateUserDto;
import cohort_65.java.forumservice.account.dto.UserDto;
import cohort_65.java.forumservice.account.model.Role;
import cohort_65.java.forumservice.account.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    final UserRepository userRepository;
    final ModelMapper modelMapper;

    @Override
    public UserDto register(RegisterUserDto dto) {
        User user = new User(dto.getLogin(), dto.getPassword(), dto.getFirstName(), dto.getLastName());
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public void removeUser(String login) {
        if (userRepository.existsByLogin(login)) {
            userRepository.deleteByLogin(login);
        }
    }

    @Override
    public UserDto getUser(String login) {
        User user = userRepository.findByLogin(login).orElseThrow();
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto updateUser(String login, UpdateUserDto dto) {
        User user = userRepository.findByLogin(login).orElseThrow();
        if (dto.getFirstName() != null) user.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) user.setLastName(dto.getLastName());
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto addRole(String login, Role role) {
        User user = userRepository.findByLogin(login).orElseThrow();
        user.addRole(role);
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto removeRole(String login, Role role) {
        User user = userRepository.findByLogin(login).orElseThrow();
        user.removeRole(role);
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }
}


