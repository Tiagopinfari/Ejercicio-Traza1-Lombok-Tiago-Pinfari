package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString(exclude = "sucursales")
@SuperBuilder
public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private String cuit;
    private String emailContacto;

    @Builder.Default
    private Set<Sucursal> sucursales = new HashSet<>();

    /*
    @Override
    public String toString() {
        return "Empresa{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", razonSocial='" + razonSocial + '\'' +
                ", cuit='" + cuit + '\'' +
                ", emailContacto='" + emailContacto + '\'' +
                ", cantidadSucursales=" + (sucursales != null ? sucursales.size() : 0) +
                '}';
    }
    */
}
