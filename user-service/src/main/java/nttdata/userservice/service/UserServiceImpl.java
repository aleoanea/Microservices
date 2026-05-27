package nttdata.userservice.service;

import lombok.RequiredArgsConstructor;
import nttdata.userservice.dto.UserDto;
import nttdata.userservice.model.Role;
import nttdata.userservice.model.User;
import nttdata.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl{

    private final UserRepository userRepository;

    public String save(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.username());
        user.setPassword(userDto.password());
        user.setRole(Role.USER);
        User saved = userRepository.save(user);
        return saved.getUsername();
    }

    public List<UserDto> getAll() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getUsername(), user.getPassword(), user.getRole().toString()))
                .toList();
    }

    public UserDto findByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User foundUser = user.get();
        return new UserDto(foundUser.getId(), foundUser.getUsername(), foundUser.getPassword(), foundUser.getRole().toString());
    }

    public UserDto findById(Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User foundUser = user.get();
        return new UserDto(foundUser.getId(), foundUser.getUsername(), foundUser.getPassword(), foundUser.getRole().toString());
    }
}
