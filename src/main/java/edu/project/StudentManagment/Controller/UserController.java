package edu.project.StudentManagment.Controller;

import edu.project.StudentManagment.DTO.User.*;
import edu.project.StudentManagment.Model.User;
import edu.project.StudentManagment.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }



    // ================= GET ALL USERS =================

    @GetMapping("/all")
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){

        List<UserResponseDto> users = userService.getAllUsers()
                .stream()
                .map(UserResponseDto::from)
                .toList();

        return ResponseEntity.ok(users);
    }



    // ================= GET USER BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(
            @PathVariable Long id
    ){

        User user = userService.getUserById(id);

        return ResponseEntity.ok(
                UserResponseDto.from(user)
        );
    }



    // ================= CREATE USER =================

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(
            @Valid @RequestBody CreateUserRequestDto request
    ){

        User user = userService.createUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UserResponseDto.from(user));
    }



    // ================= UPDATE USER =================

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequestDto request
    ){

        User user = userService.updateUser(id, request);

        return ResponseEntity.ok(
                UserResponseDto.from(user)
        );
    }



    // ================= DELETE USER =================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id
    ){

        userService.deleteUser(id);

        return ResponseEntity.ok(
                "User deleted successfully"
        );
    }



    // ================= SEARCH USER =================

    @GetMapping("/search/{username}")
    public ResponseEntity<List<UserResponseDto>> searchUser(
            @PathVariable String username
    ){

        List<UserResponseDto> users = userService.searchUsers(username)
                .stream()
                .map(UserResponseDto::from)
                .toList();

        return ResponseEntity.ok(users);
    }



    // ================= LOGIN =================

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(
            @Valid @RequestBody LoginRequestDto request
    ){

        User user = userService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(
                UserResponseDto.from(user)
        );
    }


    // ================= LOGOUT =================

    @PostMapping("/logout")
    public ResponseEntity<String> logout(){

        return ResponseEntity.ok(
                userService.logout()
        );
    }



    // ================= CHANGE PASSWORD =================

    @PutMapping("/change-password")
    public ResponseEntity<Boolean> changePassword(
            @Valid @RequestBody ChangePasswordDto request
    ){

        boolean result = userService.changePassword(
                request.getEmail(),
                request.getOldPassword(),
                request.getNewPassword()
        );

        return ResponseEntity.ok(result);
    }



    // ================= FORGET PASSWORD =================

    @PutMapping("/forget-password")
    public ResponseEntity<Boolean> forgetPassword(
            @Valid @RequestBody ForgetPasswordDto request
    ){

        boolean result = userService.forgetPassword(
                request.getEmail(),
                request.getNewPassword()
        );

        return ResponseEntity.ok(result);
    }

}