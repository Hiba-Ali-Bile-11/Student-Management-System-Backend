package edu.project.StudentManagment.Service;

import edu.project.StudentManagment.DTO.User.CreateUserRequestDto;
import edu.project.StudentManagment.DTO.User.UpdateUserRequestDto;
import edu.project.StudentManagment.Model.User;
import edu.project.StudentManagment.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // Create User
    public User createUser(CreateUserRequestDto request) {

        User user = new User(
                null,
                request.getUsername(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getRole()
        );

        return userRepository.save(user);
    }


    // Get All Users

    public List<User> getAllUsers() {

        return userRepository.findAllByOrderByIdAsc();
    }

    // Get User By Id
    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }


    // Update User
    public User updateUser(Long id, UpdateUserRequestDto request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));


        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());


        return userRepository.save(user);
    }


    // Delete User
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }


    // Search User
    public List<User> searchUsers(String username) {

        return userRepository.findByUsernameContainingIgnoreCase(username);
    }


    // Login
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));


        if(passwordEncoder.matches(password, user.getPassword())) {

            return user;
        }


        throw new RuntimeException("Invalid password");
    }


    // Logout
    public String logout() {

        return "Logout successfully";
    }


    // Change Password
    public boolean changePassword(
            String email,
            String oldPassword,
            String newPassword
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));


        if(passwordEncoder.matches(oldPassword, user.getPassword())) {

            user.setPassword(passwordEncoder.encode(newPassword));

            userRepository.save(user);

            return true;
        }


        throw new RuntimeException("Old password incorrect");
    }


    // Forget Password
    public boolean forgetPassword(
            String email,
            String newPassword
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));


        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

        return true;
    }
}