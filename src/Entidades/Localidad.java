package Entidades;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@ToString(exclude = "provincia")
public class Localidad {
    private String nombre;
    @Builder.Default
    private Set<Domicilio> domicilios = new HashSet<>();
    private Provincia provincia;
}
