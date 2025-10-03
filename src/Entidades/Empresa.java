package Entidades;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;
@Data
@Builder
@ToString(exclude = "sucursales")
public class Empresa {
    private String nombre;
    private String razonSocial;
    private int cuit;
    private String logo;
    private Long id;

    @Builder.Default
    private Set<Sucursal> sucursales = new HashSet<>();
}
