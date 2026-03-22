package com.ambrosio.crud_basics.business;

import com.ambrosio.crud_basics.infrastructure.entitys.User;
import com.ambrosio.crud_basics.infrastructure.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void saveUser(User user){
        userRepository.saveAndFlush(user);
    }

    public User findUserByEmail(String email){
        return userRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void deleteUserByEmail(String email){
        userRepository.deleteByEmail(email);
    }

    public void updateUserById(Integer id, User user){
        User foundedUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Id não encontrado"));
        User updatedUser = User.builder()
                .email(user.getEmail() != null ? user.getEmail() : foundedUser.getEmail())
                .name(user.getName() != null ?
                        user.getName() : foundedUser.getName())
                .id(foundedUser.getId())
                .build();

        userRepository.saveAndFlush(updatedUser);
    }
}
