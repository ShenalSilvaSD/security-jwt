package com.securityjwt.security_jwt.service;

import com.securityjwt.security_jwt.entity.Role;
import com.securityjwt.security_jwt.entity.User;
import com.securityjwt.security_jwt.repo.RoleRepo;
import com.securityjwt.security_jwt.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {


    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;

    public User registerNewUser(User user) {

        return userRepo.save(user);

    }

    public void initRoleAndUser() {
        // 1. Handle Admin Role
        Role adminRole = new Role();
        if (!roleRepo.existsById("Admin")) {
            adminRole.setRoleName("Admin");
            adminRole.setRoleDescription("Admin role");
            adminRole = roleRepo.save(adminRole); // Assign the saved instance
        } else {
            adminRole = roleRepo.findById("Admin").get();
        }

        // 2. Handle User Role (This was the missing part!)
        Role userRole = new Role();
        if (!roleRepo.existsById("User")) {
            userRole.setRoleName("User");
            userRole.setRoleDescription("Default role for newly registered users");
            userRole = roleRepo.save(userRole);
        } else {
            userRole = roleRepo.findById("User").get();
        }

        // 3. Create Admin User
        if (!userRepo.existsById("admin123")) {
            User adminUser = new User();
            adminUser.setUserName("admin123");
            adminUser.setUserPassword("admin@123");
            adminUser.setUserFirstName("shenal");
            adminUser.setUserLastName("silva");

            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            adminUser.setRole(adminRoles);
            userRepo.save(adminUser);
        }

        // 4. Create Standard User
        if (!userRepo.existsById("user123")) {
            User normalUser = new User();
            normalUser.setUserName("user123");
            normalUser.setUserPassword("user@123");
            normalUser.setUserFirstName("kaveen");
            normalUser.setUserLastName("perera");

            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole); // Now userRole is guaranteed to have an ID
            normalUser.setRole(userRoles);
            userRepo.save(normalUser);
        }
    }
}