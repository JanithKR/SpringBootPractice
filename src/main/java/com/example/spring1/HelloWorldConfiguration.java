package com.example.spring1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

record Person (String name , int age){};
record Address (String city , String District){};

@Configuration
public class HelloWorldConfiguration {


    @Bean
    public String name(){
        return "Janith";
    }
    @Bean
    public int age(){
        return 10;
    }
    @Bean
    public Person person(){
        var person = new  Person("kamal", 30);
        return person;
    }
    @Bean
    public Address address(){
        var address = new Address("Minuwangoda" , "Gampaha");
        return address;

    }
}
