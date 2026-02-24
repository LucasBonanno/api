package med.voll.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@Controller - annotation to traditional application web
@RestController // annotation to be used into rest application
@RequestMapping("/hello") // mapped url
class HelloController {

    @GetMapping
    public String helloWorld(){
        return "Hello World Spring!";
    }

}
