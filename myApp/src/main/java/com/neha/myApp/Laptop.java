package com.neha.myApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Primary
@Component
public class Laptop implements Computer {
    public void compile(){
        System.out.println("compiling with 404 bugs");
    }
}
