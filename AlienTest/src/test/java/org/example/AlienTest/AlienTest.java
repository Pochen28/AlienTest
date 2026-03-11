package org.example.AlienTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Alien siguiendo los estándares de la NASA.
 */
public class AlienTest {

    @Test
    void testConstructorStoresName() {
        Alien a1 = new Alien("Zorg", "MARS01");
        // Comprobamos que el nombre no es nulo y es el correcto
        assertNotNull(a1.getName());
        assertEquals("Zorg", a1.getName());
    }

    @Test
    void testConstructorStoresPlanetId() {
        Alien a1 = new Alien("Zorg", "MARS01");
        // Comprobamos que el ID del planeta se guarda fielmente
        assertEquals("MARS01", a1.getPlanetId());
    }

    @Test
    void testToStringReturnsExpectedFormat() {
        Alien a1 = new Alien("Zorg", "MARS01");
        String esperado = "Alien{name='Zorg', planetId='MARS01'}";
        // Nota: Ajusta el 'esperado' según como hayas programado el toString en Alien.java
        assertEquals(esperado, a1.toString());
    }

    @Test
    void testAliensWithSamePlanetIdAreEqual() {
        Alien a1 = new Alien("Zorg", "MARS01");
        Alien a3 = new Alien("Zorg", "MARS01");
        // Se consideran iguales si su planetId coincide (asumiendo que implementaste equals())
        assertTrue(a1.equals(a3), "Dos aliens con el mismo ID deberían ser iguales");
    }

    @Test
    void testSetNameUpdatesCorrectly() {
        Alien a1 = new Alien("Zorg", "MARS01");
        a1.setName("Xenomorph");
        assertEquals("Xenomorph", a1.getName());
    }

    @Test
    void testSetPlanetIdUpdatesCorrectly() {
        Alien a1 = new Alien("Zorg", "MARS01");
        a1.setPlanetId("LV426");
        assertEquals("LV426", a1.getPlanetId());
    }
}