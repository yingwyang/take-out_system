package com.campus.takeout.service.impl;

import com.campus.takeout.entity.*;
import com.campus.takeout.mapper.*;
import com.campus.takeout.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private ShopMapper shopMapper;
    
    @Autowired
    private DeliveryMapper deliveryMapper;
    
    @Autowired
    private AdminMapper adminMapper;

    @Override
    public User login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user != null && user.getPassword().equals(password) && user.getStatus() == 1) {
            return user;
        }
        return null;
    }

    @Override
    @Transactional
    public boolean register(User user, String roleType) {
        // 检查用户名是否已存在
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            return false;
        }
        
        // 设置默认状态为待审核
        user.setStatus(0);
        userMapper.insert(user);
        
        // 根据角色创建扩展信息
        switch (roleType) {
            case "student":
                Student student = new Student();
                student.setUserId(user.getId());
                studentMapper.insert(student);
                break;
            case "shop":
                Shop shop = new Shop();
                shop.setUserId(user.getId());
                shop.setShopName(user.getRealName() + "的店铺");
                shopMapper.insert(shop);
                break;
            case "delivery":
                Delivery delivery = new Delivery();
                delivery.setUserId(user.getId());
                delivery.setStatus(1);
                deliveryMapper.insert(delivery);
                break;
        }
        
        return true;
    }

    @Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }

    @Override
    public User getByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public List<User> getByRole(String role) {
        return userMapper.selectByRole(role);
    }

    @Override
    public List<User> getAll() {
        return userMapper.selectAll();
    }

    @Override
    public boolean update(User user) {
        return userMapper.update(user) > 0;
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        return userMapper.updateStatus(id, status) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return userMapper.deleteById(id) > 0;
    }
}
