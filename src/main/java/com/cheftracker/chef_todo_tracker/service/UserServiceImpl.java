package com.cheftracker.chef_todo_tracker.service;

import com.cheftracker.chef_todo_tracker.dto.LoginRequestDto;
import com.cheftracker.chef_todo_tracker.dto.LoginResponseDto;
import com.cheftracker.chef_todo_tracker.dto.UserDto;
import com.cheftracker.chef_todo_tracker.entity.User;
import com.cheftracker.chef_todo_tracker.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
     @Override
public UserDto saveUser(UserDto userDto) {
    User user = convertToEntity(userDto);

    user.setName(userDto.getName());
    user.setEmail(userDto.getEmail());

    // ✅ Encode password before saving
    user.setPassword(passwordEncoder.encode(userDto.getPassword()));

    user.setRole(userDto.getRole());

    User savedUser = userRepository.save(user);

    UserDto savedUserDto = new UserDto();
    savedUserDto.setUserId(savedUser.getUserId());
    savedUserDto.setName(savedUser.getName());
    savedUserDto.setEmail(savedUser.getEmail());
    savedUserDto.setRole(savedUser.getRole());

    return savedUserDto;
}


    // Convert Entity to DTO
    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }

    // Convert DTO to Entity
    private User convertToEntity(UserDto dto) {
        User user = new User();
        user.setUserId(dto.getUserId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        return user;
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
        return convertToDto(user);
    }

    // @Override
    // public UserDto createUser(UserDto userDto) {
    //     User user = convertToEntity(userDto);
    //     User saved = userRepository.save(user);
    //     return convertToDto(saved);
    //}

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    @Override
public LoginResponseDto loginUser(LoginRequestDto loginRequest) {
    Optional<User> userOptional = userRepository.findByEmail(loginRequest.getEmail());

    if (userOptional.isPresent()) {
        User user = userOptional.get();

        if (user.getPassword().equals(loginRequest.getPassword())) {
            return new LoginResponseDto("Login successful", user.getName(), user.getRole(), "someTokenValue");
        } else {
            throw new RuntimeException("Invalid password");
        }
    } else {
        throw new RuntimeException("User not found with email: " + loginRequest.getEmail());
    }
}
}
