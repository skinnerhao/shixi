package com.example.demo;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class
Demo2ApplicationTests {
    @Resource
    private UserService userService;
   private User buildUser(long i) {
       User user = new User();
       user.setUsername("user"+i);
       user.setGender("1");
       user.setProvince_id(1L);
       user.setCity_id(1L);
       user.setDistrict_id(1L);
       user.setAddress("中国");
       user.setCreateTime(new java.util.Date());
       user.setUpdateTime(new java.util.Date());
       return user;
   }
    @Test
    public void testSaveBatch() {
        List<User> list = new ArrayList<>(100000);
        long b = System.currentTimeMillis();
        for (long i = 0; i < 100000; i++) {
            list.add(buildUser(i));
            if((i+1) % 1000 == 0){
                userService.saveBatch(list);
                list.clear();
            }
        }
       long e = System.currentTimeMillis();
        System.out.println("耗时：" + (e - b));

    }

    @Test
    void testlogicdelete() {
        userService.removeById(1L);
        //
        User user =userService.getById(1L);
        System.out.println("User=" + user );
    }

}
