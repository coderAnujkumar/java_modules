package com.example.vehicle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.engin.Engine;
@Component
public class Car {
	private Engine engine;
	@Autowired
	public Car(Engine engine) {
		this.engine=engine;
	}
	public void drive() {
        engine.start();
        System.out.println("Car is running...");
    }
	
	
}
