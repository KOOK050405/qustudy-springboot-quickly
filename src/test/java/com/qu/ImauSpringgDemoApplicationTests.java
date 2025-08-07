package com.qu;

import com.qu.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class ImauSpringgDemoApplicationTests {
    @Autowired
    UserService userService;
    @Test
    void contextLoads() {
     //   userService.findUser("顶针");
        //UserService.addUser("丁家","123");
//     userService.addUser("顶针","123");
//     userService.addUser("顶加","123");
//     userService.addUser("顶一","123");
     userService.updateUser(1,"顶er","123");
     //userService.updateUser("","123");
    // userService.deleteUser ("顶针");
    // userService.deleteUser("qu");//这个不能重名吗??
//        userService.deleteUser("顶针");//把我的password123也删掉了
        //真的操了,数据库表不更新
        //不是哥们,我刚打完你就更新了?有病啊?
        //我的修改:
        //1.DB的问题,会冲突
        //2.代码的问题,没有加事务,导致数据没有更新
     /*   @Service
        public class UserService {

            @Autowired
            private UserRepository userRepository;

            // ✅ 在服务层方法添加注解
            @Transactional
            public void createUser(User user) {
                userRepository.save(user);*/
                // 无需手动commit，方法结束自动提交
           // }
        //}
       //3.自己给表加了数据
       //4.我去掉了yml中的  driver-class-name: com.mysql.cj.jdbc.Driver
    }

    @Test
    void test() {
        userService.findUser("顶针");
    }

}
