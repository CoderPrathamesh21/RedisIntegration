package com.api.redis.controller;

import com.api.redis.dao.UserDao;
import com.api.redis.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserDao userDao;

    public UserController(UserDao userDao) {
        this.userDao = userDao;
    }

    //create user
    @PostMapping
    public User createUser(@RequestBody User user) {

        user.setUserId(UUID.randomUUID().toString());
        return userDao.saveUser(user);
    }

    //get single user
    @GetMapping("/{userId}")
    public User getUser(@PathVariable("userId") String userId) {
        return userDao.getUserById(userId);
    }

    //findAll
    @GetMapping
    public List<User> getUsers() {

        Map<Object, Object> allUsers = userDao.getUsers();
        Collection<Object> values = allUsers.values();

        return values.stream().map(user -> (User) user).collect(Collectors.toList());
    }

    //update user
    @PutMapping
    public User updateUser(@RequestBody User user) {
        return userDao.updateUser(user);
    }

    //delete user
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable String userId) {
        userDao.deleteUser(userId);
    }
}
