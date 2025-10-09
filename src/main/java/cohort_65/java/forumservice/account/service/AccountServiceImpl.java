package cohort_65.java.forumservice.account.service;

import cohort_65.java.forumservice.account.dao.UserRepository;
import cohort_65.java.forumservice.account.dto.RegisterUserDto;
import cohort_65.java.forumservice.account.dto.UpdateUserDto;
import cohort_65.java.forumservice.account.dto.UserDto;
import cohort_65.java.forumservice.exceptionHandler.UserAlreadyExistsException;
import cohort_65.java.forumservice.exceptionHandler.UserNotFoundException;
import cohort_65.java.forumservice.account.model.Role;
import cohort_65.java.forumservice.account.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    final UserRepository userRepository;
    final ModelMapper modelMapper;
    final PasswordEncoder passwordEncoder;

    @Override
    public UserDto register(RegisterUserDto dto) {
        // Проверяем, существует ли уже пользователь с таким логином
        if (userRepository.existsByLogin(dto.getLogin())) {
            throw new UserAlreadyExistsException(dto.getLogin());
        }
        
        User user = new User(dto.getLogin(), dto.getPassword(), dto.getFirstName(), dto.getLastName());
        String password = passwordEncoder.encode(user.getPassword());
        user.setPassword(password);
        
        // Добавляем роль ADMIN для первого пользователя, остальным USER
        if (userRepository.count() == 0) {
            user.addRole(Role.ADMIN);
        } else {
            user.addRole(Role.USER);
        }
        
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public void removeUser(String login) {
        if (!userRepository.existsByLogin(login)) {
            throw new UserNotFoundException(login);
        }
        userRepository.deleteByLogin(login);
    }

    @Override
    public UserDto getUser(String login) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new UserNotFoundException(login));
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto updateUser(String login, UpdateUserDto dto) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new UserNotFoundException(login));
        if (dto.getFirstName() != null) user.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) user.setLastName(dto.getLastName());
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto addRole(String login, Role role) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new UserNotFoundException(login));
        user.addRole(role);
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto removeRole(String login, Role role) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new UserNotFoundException(login));
        user.removeRole(role);
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public void updatePassword(String login, String newPassword) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new UserNotFoundException(login));
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }
}


