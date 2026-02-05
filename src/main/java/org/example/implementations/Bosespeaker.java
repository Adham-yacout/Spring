package org.example.implementations;

import org.example.interfaces.Speakers;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Bosespeaker implements Speakers {
    @Override
    public String makeSound() {

        return "Bose speakers working";
    }
}
