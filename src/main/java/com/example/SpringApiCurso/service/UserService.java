package com.example.SpringApiCurso.service;

import com.example.SpringApiCurso.api.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private List<User> userList;

    public UserService(){
        userList = new ArrayList<>();

        User user1 = new User( 1, "Sergio", 21,"yo@gmai.com");
        User useer2 = new User(2,"Pedro",22,"pedro@gmail.com");
        User user3 = new User(3,"Perenganito",24,"Perenganito@gmail.com");

        userList.addAll(Arrays.asList(user1,useer2,user3));
    }
    public Optional<User> getUser(Integer id) {
        Optional optional = Optional.empty();
        for (User user:userList){
            if(id == user.getId()){
                optional = Optional.of(user);
                return optional;
            }
        }
        return optional;
    }
}
