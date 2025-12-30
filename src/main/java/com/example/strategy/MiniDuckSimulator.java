package com.example.strategy;

import com.example.strategy.behavior.fly.FlyRocketPowered;

public class MiniDuckSimulator {
    public static void main(String[] args) {
        System.out.println("--- Mallard Duck Simulation ---");
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack(); // Delegates to Quack behavior
        mallard.performFly();   // Delegates to FlyWithWings behavior
        mallard.swim();
        System.out.println("-----------------------------\\n");

        System.out.println("--- Model Duck Simulation ---");
        Duck model = new ModelDuck();
        model.display();
        // The first call to performFly delegates to the FlyNoWay object
        // set in the ModelDuck's constructor.
        model.performFly();

        // Now, we change the model duck's flying behavior at runtime.
        // This wouldn't be possible if the implementation lived inside the Duck class.
        model.setFlyBehavior(new FlyRocketPowered());

        // The second call to performFly delegates to the new FlyRocketPowered behavior.
        model.performFly();
        System.out.println("---------------------------");
    }
}

