package com.cheftracker.chef_todo_tracker.service;

import com.cheftracker.chef_todo_tracker.dto.LoginRequestDto;
import com.cheftracker.chef_todo_tracker.dto.LoginResponseDto;
import com.cheftracker.chef_todo_tracker.dto.UserDto;
import com.cheftracker.chef_todo_tracker.service.UserService;
import java.util.List;

public interface UserService {
    UserDto saveUser(UserDto userDto);
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    //UserDto createUser(UserDto userDto);
    void deleteUser(Long id);
    LoginResponseDto loginUser(LoginRequestDto loginRequest);
}



