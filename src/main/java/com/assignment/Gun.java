package com.assignment;

import org.springframework.stereotype.Component;

@Component
public class Gun implements Weapon {
    public void attack() {
        System.out.println("Attack with Gun");
    }
}
