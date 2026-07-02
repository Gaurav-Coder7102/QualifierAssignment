package com.assignment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Warrior {
    @Autowired
    @Qualifier("sword")
    private Weapon weapon;

    public void fight() {
        weapon.attack();
    }
}
