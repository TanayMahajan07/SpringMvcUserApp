package com.example.SpringMvcUserApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.SpringMvcUserApp.entity.User;
import com.example.SpringMvcUserApp.service.UserService;

import java.util.List;


@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;

    @GetMapping("/test")
    public String test(){
        return "login";
    }

    @GetMapping({"/",""})
    public String getIndexPage(){
        return "index";
    }

    @GetMapping("/login")
    public String getLoginPage(){
        return "login";
    }

    @GetMapping("/register")
    public  String getRegisterPage(){
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user ,Model model ) {
    	
    	Boolean isExist= userService.registerUser(user);

    	if(isExist) {
    		model.addAttribute("message", "user already exist");
    		System.err.println("user exist");
    		return "register";
    	}
    	
    	model.addAttribute("message","user registereed successfuly");
    	System.err.println("user created successfully");
    	return "login";
    }

    @GetMapping("/userDetails")
    public String getUserById(@RequestParam Long id,Model model){
        User user =userService.getUsrById(id);

        if (user==null){
            model.addAttribute("user","no user found with id :"+id);
        }
        model.addAttribute("user",user);
        return "user-details";
    }

    @GetMapping("/allUserDetails")
    public String getAllUsers (Model model){
        List<User> userList = userService.getAllUsers();

        userList.stream().forEach(user-> System.out.println(user));

        model.addAttribute("users",userList);
        return "allUserDetails";
    }


}
