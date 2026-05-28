package sorveteria.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SorveteTest {

    @Test
    void deveRetornarTamanhoSorvete() {
        Sorvete sorvete = new Sorvete();
        sorvete.setTamanho("Grande");

        assertEquals("Grande", sorvete.getTamanho());
    }

    @Test
    void deveRetornarQtdBolasSorvete() {
        Sorvete sorvete = new Sorvete();
        sorvete.setTamanho("Médio");

        assertEquals(2, sorvete.getQtdBolas());
    }

    @Test
    void deveRetornarPequenoParaUmaBola() {
        Sorvete sorvete = new Sorvete();
        sorvete.setTamanho("Pequeno");

        assertEquals(1, sorvete.getQtdBolas());
    }
}