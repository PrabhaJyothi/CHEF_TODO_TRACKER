// package com.cheftracker.chef_todo_tracker.config;

// import com.cheftracker.chef_todo_tracker.entity.User;
// import com.cheftracker.chef_todo_tracker.repository.UserRepository;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.password.PasswordEncoder;

// @Configuration
// public class DataInitializer {

//     @Bean
//     CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//         return args -> {
//             if (userRepository.findByEmail("admin@example.com").isEmpty()) {
//                 User admin = new User();
//                 admin.setName("Admin");
//                 admin.setEmail("admin@example.com");
//                 admin.setPassword(passwordEncoder.encode("admin123"));
//                 admin.setRole("ADMIN");

//                 userRepository.save(admin);
//                 System.out.println("✅ Admin user created with email: admin@example.com and password: admin123");
//             } else {
//                 System.out.println("ℹ️ Admin user already exists");
//             }
//         };
//     }
// }
