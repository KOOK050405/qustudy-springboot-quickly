package com.qu.controller;

import com.qu.service.UserService;
import com.qu.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;


    @RequestMapping(value = "/addUser", method = RequestMethod.POST)

    public String addUser
        (@RequestParam("username") String username,
         @RequestParam("password") String password)
{
   userService.addUser(username,password);
   return Result.okGetString();

}

}
