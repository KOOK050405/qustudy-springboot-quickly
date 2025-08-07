package com.qu.service;

import com.qu.dao.UserDao;
import com.qu.pojo.UserPojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    @Autowired
    UserDao userDao;
    public void addUser(String username,String password)
    {
        userDao.insert(new UserPojo(username,password));
    }
    public  void deleteUser(String username)
    {
        userDao.deleteById(username);
    }

    public void  findUser(String username)
    {
        userDao.selectById(username);
        System.out.println(userDao.selectById(username));
    }
    public void updateUser(Integer id,  String username,String password)
    {
        userDao.updateById(new UserPojo(username,password));

    }
}