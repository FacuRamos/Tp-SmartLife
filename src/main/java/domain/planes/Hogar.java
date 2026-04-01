package domain.planes;

import domain.Cliente;

public class Hogar implements Plan{
    private Integer tarifa;

    @Override
    public double costoMensual(Cliente cliente){
        return tarifa;
    };
}
