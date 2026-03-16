package test;

import modelo.mascota;
import org.junit.Test;
import static org.junit.Assert.*;

public class MascotaTest {

    @Test
    public void testAlimentar() {

        mascota m = new mascota();

        int energiaInicial = m.getEnergia();

        m.alimentar();

        assertEquals(energiaInicial + 20, m.getEnergia());
    }

    @Test
    public void testJugar() {

        mascota m = new mascota();

        int felicidadInicial = m.getFelicidad();

        m.jugar();

        assertEquals(felicidadInicial + 25, m.getFelicidad());
    }

    @Test
    public void testEstaViva() {

        mascota m = new mascota();

        assertTrue(m.estaViva());
    }
}