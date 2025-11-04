package com.example.welcomeco;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
@GetMapping("/name")
public String myName(){
return "My name is Shahad Mohammed.";
}
//
//@GetMapping("/age")
//    public String myAge(){
//        return "My age is ";}
@GetMapping("/age")
public int age(){
return 25;}
@GetMapping("/health")
public String health(){
return  "Server health is up and running well.";}
@GetMapping("/check/status")
public String status(){
return "Everything is Okay!";
}
@GetMapping("/names")
public String[] names(){
String names[] = {"Haya","Rawan","Wejdan","Shahad","Asia"};
return names;
}
}
//