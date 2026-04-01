package domain.planes;

import domain.Cliente;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Coorporativo implements Plan{
    private Integer tarifa;
    private Integer descuento;

    public Coorporativo(Integer tarifa, Integer descuento){
        this.tarifa = tarifa;
        this.descuento = descuento;
    }

    @Override
    public double costoMensual(Cliente cliente){
        double total;

        total = tarifa - ((tarifa * descuento)/100);

        return total;
    };
}
