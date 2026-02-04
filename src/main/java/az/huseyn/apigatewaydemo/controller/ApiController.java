package az.huseyn.apigatewaydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gateway")
public class ApiController {

    @GetMapping
    public String hello(){
        return "Hello World";
    }
}
