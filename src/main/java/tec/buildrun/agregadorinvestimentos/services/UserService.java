package tec.buildrun.agregadorinvestimentos.services;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import tec.buildrun.agregadorinvestimentos.domain.dtos.UserDtoRequest;
import tec.buildrun.agregadorinvestimentos.domain.dtos.UserUpdateDtoRequest;
import tec.buildrun.agregadorinvestimentos.entity.User;
import tec.buildrun.agregadorinvestimentos.processors.UserUpdateProcessor;
import tec.buildrun.agregadorinvestimentos.repositories.UserRepository;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserUpdateProcessor userUpdateProcessor;

    public UserService(UserRepository userRepository, UserUpdateProcessor userUpdateProcessor) {
        this.userRepository = userRepository;
        this.userUpdateProcessor = userUpdateProcessor;
    }

    public UUID createUser(UserDtoRequest userDtoRequest) {

        User user = new User(userDtoRequest.username(),
                            userDtoRequest.email(),
                            userDtoRequest.password());

        User save = userRepository.save(user);

        return save.getUserId();
    }

    public Optional<User> getUserById(String userId) {

        Optional<User> id = userRepository.findById(UUID.fromString(userId));

        return id;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void updateUserById(String userId, UserUpdateDtoRequest userUpdateDtoRequest) {

        UUID uuid = UUID.fromString(userId);
        User userById = userRepository.findById(uuid).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));

        userUpdateProcessor.applyUpdates(userById, userUpdateDtoRequest);

        userRepository.save(userById);
    }

    public void deleteById(String userId) {
        UUID uuid = UUID.fromString(userId);

        boolean userExists = userRepository.existsById(uuid);

        if (userExists) {
            userRepository.deleteById(uuid);
        }
    }
}
