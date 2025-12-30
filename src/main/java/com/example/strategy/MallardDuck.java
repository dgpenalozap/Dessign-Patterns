package com.example.strategy;

import com.example.strategy.behavior.fly.FlyWithWings;
import com.example.strategy.behavior.quack.Quack;

public class MallardDuck extends Duck {

    public MallardDuck() {
        // A MallardDuck uses the Quack class to handle its quack,
        // so when performQuack is called, the responsibility is delegated to the Quack object.
        quackBehavior = new Quack();
        // And it uses FlyWithWings as its FlyBehavior type.
        flyBehavior = new FlyWithWings();
    }

    @Override
    public void display() {
        System.out.println("I'm a real Mallard duck");
    }
}
