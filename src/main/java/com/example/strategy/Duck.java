package com.example.strategy;

import com.example.strategy.behavior.fly.FlyBehavior;
import com.example.strategy.behavior.quack.QuackBehavior;

public abstract class Duck {
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    public Duck() {
    }

    public abstract void display();

    public void performFly() {
        flyBehavior.fly();
    }

    public void performQuack() {
        quackBehavior.quack();
    }

    public void swim() {
        System.out.println("All ducks float, even decoys!");
    }

    // Method to change flying behavior at runtime
    public void setFlyBehavior(FlyBehavior fb) {
        System.out.println("Changing fly behavior...");
        this.flyBehavior = fb;
    }

    // Method to change quacking behavior at runtime
    public void setQuackBehavior(QuackBehavior qb) {
        System.out.println("Changing quack behavior...");
        this.quackBehavior = qb;
    }
}
