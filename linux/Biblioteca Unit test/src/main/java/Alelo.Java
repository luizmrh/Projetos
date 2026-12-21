package br.com.concilia.testes;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AleloAssertions {

    public static void validar(AleloConfig alelo) {

        assertEquals(
            5,
            alelo.getQuantidadeCamposNsu(),
            "A Alelo deve possuir 5 campos de NSU"
        );

        assertEquals(
            5,
            alelo.getQuantidadeCamposAutorizacao(),
            "A Alelo deve possuir 5 campos de autorização"
        );
    }
}