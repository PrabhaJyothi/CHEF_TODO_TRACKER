package com.cheftracker.chef_todo_tracker.controller;

import com.cheftracker.chef_todo_tracker.service.UserService;
import com.cheftracker.chef_todo_tracker.dto.LoginRequestDto;
import com.cheftracker.chef_todo_tracker.dto.LoginResponseDto;
import com.cheftracker.chef_todo_tracker.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDto>> getUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveUser(userDto));
    }
//     @PostMapping("/register")
// public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto) {
//     try {
//         UserDto savedUser = userService.saveUser(userDto);
//         return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
//     } catch (Exception e) {
//         e.printStackTrace();  // Add this to show error in console
//         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//     }
// }
@PostMapping("/register")

public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto) {
    System.out.println("✅ Inside /register endpoint");
    System.out.println("Received user: " + userDto.getName()); // debug log
    return ResponseEntity.ok(userDto);
}

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginRequestDto loginRequest) {
    LoginResponseDto response = userService.loginUser(loginRequest);
    System.out.println(">>> Inside login endpoint, received user = " + loginRequest.getEmail());
    return ResponseEntity.ok(response);
}
}
