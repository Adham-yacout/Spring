package org.example;

import org.example.beans.Person;
import org.example.beans.Vehicle;
import org.example.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        String[] persons = context.getBeanNamesForType(Person.class);
        Person person = context.getBean(Person.class);
        String[] names = context.getBeanNamesForType(Vehicle.class);
        person.getVehicle().getVehicleServices().playmusic();
        person.getVehicle().getVehicleServices().moveVehicle();

//        Vehicle Vehicle = context.getBean(Vehicle.class);
//        System.out.println("Person name from Spring Context is: " + person.getName());
//        System.out.println("Vehicle name from Spring Context is: " + Vehicle.getName());
//        System.out.println("Vehicle that Person own is: " + person.getVehicle());
    }
}