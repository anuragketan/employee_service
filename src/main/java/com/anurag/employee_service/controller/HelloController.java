package com.anurag.employee_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//This annotation indicates that this class is a REST controller, which means it will handle HTTP requests and return responses in a RESTful manner.
// What if I dont give RestController ?
// If you don't use @RestController, you would typically use @Controller instead. The @Controller annotation is used for traditional Spring MVC controllers that return views (like JSPs or Thymeleaf templates). In contrast, @RestController is a specialized version of @Controller that combines it with @ResponseBody, which means that the methods in a @RestController will return data directly in the response body (usually as JSON) rather than rendering a view. So, if you don't use @RestController and just use @Controller, you would need to add @ResponseBody to each method to achieve the same effect of returning data directly in the response body.
// What if I dont use any annotation?
// If you don't use any annotation on the class, it won't be recognized as a Spring component, and it won't be able to handle HTTP requests. In that case, the methods inside the class won't be mapped to any endpoints, and you won't be able to access them through HTTP requests. Essentially, the class would just be a regular Java class without any special behavior in the context of a Spring application.
public class HelloController{
    @GetMapping("/hello")
    // If there is no annotation like Controller or RestController and I use GetMapping then?
    // If you use @GetMapping without any class-level annotation like @Controller or @RestController, the method will not be mapped to any HTTP endpoint. The @GetMapping annotation is used to map HTTP GET requests to specific handler methods, but it requires the class to be recognized as a Spring component (like a controller) to function properly. Without the class being annotated with @Controller or @RestController, the Spring framework won't know to scan it for request mappings, and the method won't be accessible via HTTP requests.
    public String hello(){
        return "Hello, Employee Service!";
    }
}
