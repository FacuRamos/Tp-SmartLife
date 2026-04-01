package domain.planes;

import domain.Cliente;

public class Comercio implements Plan{
    private Integer tarifa;
    private Integer adicional;
    @Override
    public double costoMensual(Cliente cliente){

        return tarifa + (cliente.getDispositivos() * adicional);
    };
}
