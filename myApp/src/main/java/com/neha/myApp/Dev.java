package com.neha.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component // to hand over the object creation and management to spring framework
@Qualifier("laptop")

public class Dev {
    @Autowired //**********       field injection   ********
    private Computer comp;
    public void build(){

        comp.compile();

        System.out.println("working on awesome projects");
    }

}
