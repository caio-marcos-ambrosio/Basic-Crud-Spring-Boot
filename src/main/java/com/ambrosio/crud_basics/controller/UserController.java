package com.ambrosio.crud_basics.controller;

import com.ambrosio.crud_basics.business.UserService;
import com.ambrosio.crud_basics.infrastructure.entitys.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<Void> saveUser(
            @RequestBody
            User user // Usar DTO, pois da forma atual, com entity, estamos expondo tudo que vem da tabela no banco, incluindo senha e ID
    ){
        userService.saveUser(user);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<User> findUserByEmail(
            @RequestParam
            String email
    ){
        return ResponseEntity.ok(userService.findUserByEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUserByEmail(
            @RequestParam
            String email
    ){
        userService.deleteUserByEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateUserById(
            @RequestParam
            Integer id,
            @RequestBody
            User user
    ){
        userService.updateUserById(id, user);
        return ResponseEntity.ok().build();
    }
}
