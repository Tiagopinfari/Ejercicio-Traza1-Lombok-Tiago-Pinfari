package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString(exclude = "empresa")
@SuperBuilder
public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean casaMatriz;
    private Domicilio domicilio;
    private Empresa empresa;
    private String telefonoContacto;

    /*
    @Override
    public String toString() {
        return "Sucursal{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", horarioApertura=" + horarioApertura +
                ", horarioCierre=" + horarioCierre +
                ", casaMatriz=" + casaMatriz +
                ", telefonoContacto='" + telefonoContacto + '\'' +
                ", domicilio=" + (domicilio != null ? domicilio.getCalle() + " " + domicilio.getNumero() : "null") +
                '}';
    }
     */
}
