package com.campus.takeout.service;

import com.campus.takeout.entity.User;
import java.util.List;

public interface UserService {
    
    User login(String username, String password);
    
    boolean register(User user, String roleType);
    
    User getById(Long id);
    
    User getByUsername(String username);
    
    List<User> getByRole(String role);
    
    List<User> getAll();
    
    boolean update(User user);
    
    boolean updateStatus(Long id, Integer status);
    
    boolean delete(Long id);
}
