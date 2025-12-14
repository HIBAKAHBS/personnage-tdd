package com.hiba.personnage;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PersonnageTest {@Test
void orientation_initiale_est_nord() {
    Personnage p = new Personnage();
    assertEquals(Orientation.NORD, p.getOrientation());
}

}