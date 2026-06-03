package com.api.redis.dao;

import com.api.redis.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserDao {

    private final RedisTemplate<String, Object> redisTemplate;

    public UserDao(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    private static final String KEY = "USER";

    //save user
    public User saveUser(User user) {
        redisTemplate.opsForHash().put(KEY, user.getUserId(), user);
        return user;
    }

    //get user by id
    public User getUserById(String userId) {
        return (User) redisTemplate.opsForHash().get(KEY, userId);
    }

    //findAll
    public Map<Object, Object> getUsers() {
        return (Map<Object, Object>) redisTemplate.opsForHash().entries(KEY);
    }

    //update user
    public User updateUser(User user) {
        redisTemplate.opsForHash().put(KEY, user.getUserId(), user);
        return user;
    }

    //delete user
    public void deleteUser(String userId) {
        redisTemplate.opsForHash().delete(KEY, userId);
    }


}
