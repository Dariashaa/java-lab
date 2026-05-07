package com.example.controller;


import org.springframework.web.bind.annotation.GetMapping ;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController ;


@RestController
public class HelloController {

@GetMapping ("/hello")
public String sayHello () {
    return "Привет, Spring Boot!";
}

@GetMapping ("/goodbye")
public String sayBye(){
    return "До свидания, Spring Boot!";
}

@GetMapping ("/greet")
public String greeting1(@RequestParam String name) {
    return "Привет, " + name + "!";
} 

@GetMapping ("/greet2")
public String greeting2(@RequestParam String name, @RequestParam Integer age) {
    return "Имя: " + name + "<br>Возраст:" + age;
} 

}




