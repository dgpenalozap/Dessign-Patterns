package com.example.strategy.behavior.fly;

// This class is added to show that we can add new behaviors anytime
public class FlyRocketPowered implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("I'm flying with a rocket!");
    }
}
