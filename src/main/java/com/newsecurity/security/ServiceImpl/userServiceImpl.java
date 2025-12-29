package com.newsecurity.security.ServiceImpl;

import com.newsecurity.security.Services.userService;
import com.newsecurity.security.dtos.UserDTO;
import com.newsecurity.security.models.AppRole;
import com.newsecurity.security.models.Role;
import com.newsecurity.security.models.User;
import com.newsecurity.security.repositories.RoleRepository;
import com.newsecurity.security.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userServiceImpl implements userService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void updateUserRole(Long userId, String roleName) {
        User user  =  userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User Not found"));
        AppRole appRole = AppRole.valueOf(roleName);
        Role role = roleRepository.findByRoleName(appRole)
                .orElseThrow(()->new RuntimeException("Role not found"));
        user.setRole(role);
        userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserDTO getUserById(Long id) {
        return convertToDto(userRepository.findById(id).orElseThrow());
    }

    private UserDTO convertToDto(User user) {
        return new UserDTO(
             user.getUserId(),
             user.getUserName(),
             user.getEmail(),
             user.isAccountNonLocked(),
             user.isTwoFactorEnabled(),
             user.isCredentialsNonExpired(),
             user.isEnabled(),
             user.getCredentialsExpiryDate(),
             user.getAccountExpiryDate(),
             user.getTwoFactorSecret(),
             user.isTwoFactorEnabled(),
             user.getSignUpMethod(),
             user.getRole(),
             user.getCreatedDate(),
             user.getUpdatedDate()
        );
    }
}
