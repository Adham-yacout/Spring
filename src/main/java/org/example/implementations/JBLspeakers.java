package org.example.implementations;

import org.example.interfaces.Speakers;
import org.springframework.stereotype.Component;

@Component
public class JBLspeakers implements Speakers {

    @Override
    public String makeSound() {
        return "JBL speakers working";
    }
}
