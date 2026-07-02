package com.assignment;

import org.springframework.stereotype.Component;

@Component
public class Sword implements Weapon {
    public void attack() {
        System.out.println("Attack with Sword");
    }
}
