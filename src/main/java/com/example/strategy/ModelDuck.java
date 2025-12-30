package com.example.strategy;

import com.example.strategy.behavior.fly.FlyNoWay;
import com.example.strategy.behavior.quack.Quack;

public class ModelDuck extends Duck {

    public ModelDuck() {
        // A model duck starts off not being able to fly.
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I'm a model duck");
    }
}
