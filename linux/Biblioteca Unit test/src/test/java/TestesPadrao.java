import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AleloTest {

    @Test
    public void devePossuirCincoCamposNsu() {

        AleloConfig alelo = new AleloConfig(5, 5);

        assertEquals(5, alelo.getQuantidadeCamposNsu());
    }

    @Test
    public void devePossuirCincoCamposAutorizacao() {

        AleloConfig alelo = new AleloConfig(5, 5);

        assertEquals(5, alelo.getQuantidadeCamposAutorizacao());
    }
}