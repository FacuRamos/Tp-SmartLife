package domain;

import domain.planes.Plan;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cliente {
    private Plan plan;
    private Integer dispositivos;

    public Cliente(Plan plan, Integer dispositivos){
        this.plan = plan;
        this.dispositivos = dispositivos;
    }


    public double MontoMensual() {
        return  plan.costoMensual(this);
    }
}
