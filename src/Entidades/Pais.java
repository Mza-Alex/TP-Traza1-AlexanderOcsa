package Entidades;

import lombok.Builder;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
public class Pais {
    private String nombre;
    @Builder.Default
    private Set<Provincia> provincias = new HashSet<>();
}
