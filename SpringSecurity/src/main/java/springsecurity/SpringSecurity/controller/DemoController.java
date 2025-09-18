package springsecurity.SpringSecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/DemoController")
public class DemoController {

    @GetMapping("/get")
    public  void getName(){
        System.out.println("In controller");
    }
}
