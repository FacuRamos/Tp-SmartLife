package domain;

import domain.planes.Coorporativo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    public void ClienteCorpo(){
        Cliente cliente = new Cliente(new Coorporativo(100,5), 100);

        Assertions.assertEquals(95, cliente.getPlan().costoMensual(cliente));

    }
}