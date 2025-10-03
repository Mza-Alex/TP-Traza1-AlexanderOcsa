package Entidades;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@Builder
@ToString(exclude = "localidad")

public class Domicilio {
    private String calle;
    private int numero;
    private int CP;
    private Localidad localidad;
    private Sucursal sucursal;
}
