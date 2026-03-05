package com.springsecurity.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;


@RequestMapping("/about_us")
@RestController
public class AbaoutUsController {
    @GetMapping
    public Map<String,String> About_us(){
        return Collections.singletonMap("msj","About us");
    }
}
