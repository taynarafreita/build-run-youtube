package tec.buildrun.agregadorinvestimentos.controllers;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tec.buildrun.agregadorinvestimentos.domain.dtos.UserDtoRequest;
import tec.buildrun.agregadorinvestimentos.domain.dtos.UserUpdateDtoRequest;
import tec.buildrun.agregadorinvestimentos.entity.User;
import tec.buildrun.agregadorinvestimentos.services.UserService;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/v1/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody UserDtoRequest body) {

        UUID userId = userService.createUser(body);

        return ResponseEntity.created(URI.create("/v1/users/" + userId.toString())).build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable("userId") String userId) {

        Optional<User> userById = userService.getUserById(userId);

        if (userById.isPresent()) {
            return ResponseEntity.ok(userById.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> listUsers() {

        List<User> allUsers = userService.getAllUsers();

        return ResponseEntity.ok(allUsers);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Void> updateUserById(@PathVariable("userId") String userId,
                                               @RequestBody UserUpdateDtoRequest updateUser) {

        userService.updateUserById(userId, updateUser);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteById(@PathVariable("userId") String userId) {

        userService.deleteById(userId);

       return ResponseEntity.noContent().build();

    }
}
