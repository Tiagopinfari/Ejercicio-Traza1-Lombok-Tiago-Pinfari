import Entidades.*;
import Repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> empresaRepo = new InMemoryRepository<>();

        // Crear país
        Pais argentina = Pais.builder()
                .id(1L)
                .nombre("Argentina")
                .continente("América del Sur")
                .build();

        // Provincia Buenos Aires
        Provincia buenosAires = Provincia.builder()
                .id(1L)
                .nombre("Buenos Aires")
                .codigoIso("AR-B")
                .pais(argentina)
                .build();

        // Localidad CABA
        Localidad caba = Localidad.builder()
                .id(1L)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        // Domicilio para CABA
        Domicilio domCaba = Domicilio.builder()
                .id(1L)
                .calle("Av. Corrientes")
                .numero(1000)
                .barrio("Microcentro")
                .cp(1000)
                .localidad(caba)
                .build();

        // Localidad La Plata
        Localidad laPlata = Localidad.builder()
                .id(2L)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        // Domicilio para La Plata
        Domicilio domLaPlata = Domicilio.builder()
                .id(2L)
                .calle("Calle 50")
                .numero(200)
                .barrio("Centro")
                .cp(1900)
                .localidad(laPlata)
                .build();

        // Provincia Córdoba
        Provincia cordoba = Provincia.builder()
                .id(2L)
                .nombre("Córdoba")
                .codigoIso("AR-X")
                .pais(argentina)
                .build();

        // Localidad Córdoba Capital
        Localidad cordobaCapital = Localidad.builder()
                .id(3L)
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        // Domicilio Córdoba Capital
        Domicilio domCordoba = Domicilio.builder()
                .id(3L)
                .calle("Bv. San Juan")
                .numero(500)
                .barrio("Centro")
                .cp(5000)
                .localidad(cordobaCapital)
                .build();

        // Localidad Villa Carlos Paz
        Localidad vcp = Localidad.builder()
                .id(4L)
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();

        // Domicilio Villa Carlos Paz
        Domicilio domVcp = Domicilio.builder()
                .id(4L)
                .calle("Av. San Martín")
                .numero(1200)
                .barrio("Centro")
                .cp(5152)
                .localidad(vcp)
                .build();

        // 6. Sucursales
        Sucursal suc1 = Sucursal.builder()
                .id(1L)
                .nombre("Sucursal CABA")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .casaMatriz(true)
                .telefonoContacto("11-1111-1111")
                .domicilio(domCaba)
                .build();

        Sucursal suc2 = Sucursal.builder()
                .id(2L)
                .nombre("Sucursal La Plata")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .casaMatriz(false)
                .telefonoContacto("221-2222-2222")
                .domicilio(domLaPlata)
                .build();

        Sucursal suc3 = Sucursal.builder()
                .id(3L)
                .nombre("Sucursal Córdoba Capital")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .casaMatriz(true)
                .telefonoContacto("351-3333-3333")
                .domicilio(domCordoba)
                .build();

        Sucursal suc4 = Sucursal.builder()
                .id(4L)
                .nombre("Sucursal Villa Carlos Paz")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .casaMatriz(false)
                .telefonoContacto("3541-4444-4444")
                .domicilio(domVcp)
                .build();

        // 7. Empresas
        Empresa emp1 = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1")
                .razonSocial("Empresa Uno SA")
                .cuit("20-11111111-1")
                .emailContacto("contacto@empresa1.com")
                .sucursales(new HashSet<>(Set.of(suc1, suc2)))
                .build();

        Empresa emp2 = Empresa.builder()
                .id(2L)
                .nombre("Empresa 2")
                .razonSocial("Empresa Dos SRL")
                .cuit("30-22222222-2")
                .emailContacto("info@empresa2.com")
                .sucursales(new HashSet<>(Set.of(suc3, suc4)))
                .build();

        // Relacionar sucursales con empresas
        suc1.setEmpresa(emp1);
        suc2.setEmpresa(emp1);
        suc3.setEmpresa(emp2);
        suc4.setEmpresa(emp2);

        // Guardar empresas en el repositorio
        empresaRepo.save(emp1);
        empresaRepo.save(emp2);

        // Resultados

        // Mostrar todas las empresas
        System.out.println("Todas las empresas:");
        empresaRepo.findAll().forEach(System.out::println);

        // Buscar una empresa por ID
        System.out.println("\nBuscar empresa con ID=1:");
        empresaRepo.findById(1L).ifPresent(System.out::println);

        // Buscar empresa por nombre
        System.out.println("\nBuscar empresa por nombre 'Empresa 2':");
        empresaRepo.findByProperty("nombre", "Empresa 2").forEach(System.out::println);

        // Actualizar datos de una empresa por ID (ej: modificar CUIT)
        System.out.println("\nActualizar CUIT de Empresa con ID=1:");
        Empresa emp1Updated = Empresa.builder()
                .id(1L)
                .nombre(emp1.getNombre())
                .razonSocial(emp1.getRazonSocial())
                .cuit("20-99999999-9") // nuevo CUIT
                .emailContacto(emp1.getEmailContacto())
                .sucursales(emp1.getSucursales())
                .build();
        empresaRepo.updateById(1L, emp1Updated);
        empresaRepo.findById(1L).ifPresent(System.out::println);

        // Eliminar una empresa por ID
        System.out.println("\nEliminar Empresa con ID=2:");
        empresaRepo.removeById(2L);
        empresaRepo.findAll().forEach(System.out::println);
    }
}