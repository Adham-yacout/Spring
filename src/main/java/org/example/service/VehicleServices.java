package org.example.service;

import org.example.interfaces.Speakers;
import org.example.interfaces.Tyres;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class VehicleServices {

    private final Map<String, Speakers> speakersMap; // all speakers
    private final Map<String, Tyres> tyresMap;       // all tyres

    @Autowired
    public VehicleServices(Map<String, Speakers> speakersMap, Map<String, Tyres> tyresMap) {
        this.speakersMap = speakersMap;
        this.tyresMap = tyresMap;
    }

    // Play music dynamically based on brand
    public void playMusic(String brand) {
        Speakers speakers = speakersMap.get(brand);
        if (speakers != null) {
            System.out.println(speakers.makeSound());
        } else {
            System.out.println("No speakers found for brand: " + brand);
        }
    }

    // Move vehicle dynamically based on tyre type
    public void moveVehicle(String tyreBrand) {
        Tyres tyre = tyresMap.get(tyreBrand);
        if (tyre != null) {
            System.out.println(tyre.rotate());
        } else {
            System.out.println("No tyres found for brand: " + tyreBrand);
        }
    }

    // Optional getters for testing
    public Map<String, Speakers> getSpeakersMap() {
        return speakersMap;
    }

    public Map<String, Tyres> getTyresMap() {
        return tyresMap;
    }
}
