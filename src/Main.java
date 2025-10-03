import Entidades.*;
import Repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> RepositorioEmpresa = new InMemoryRepository<>();
        Pais argentina = Pais.builder()
                .nombre("Argentina")
                .build();
        Provincia Buenos_Aires = Provincia.builder()//Creacion de Buenos Aires
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();
        argentina.getProvincias().add(Buenos_Aires);

        Localidad caba = Localidad.builder()//Creacion de Caba
                .nombre("Caba")
                .provincia(Buenos_Aires)
                .build();
        Buenos_Aires.getLocalidades().add(caba);

        Domicilio domi1 = Domicilio.builder()//Domicilio de Caba
                .calle("Calle Reconquista")
                .numero(120)
                .localidad(caba)
                .CP(1250)
                .build();
        caba.getDomicilios().add(domi1);

        Localidad la_plata = Localidad.builder()//Creacion de La Plata
                .nombre("La Plata")
                .provincia(Buenos_Aires)
                .build();
        Buenos_Aires.getLocalidades().add(la_plata);

        Domicilio domi2 = Domicilio.builder()
                .calle("Calle Espejo")
                .numero(740)
                .localidad(la_plata)
                .CP(1900)
                .build();
        la_plata.getDomicilios().add(domi2);

        Provincia cordoba = Provincia.builder()//Creacion de Córdoba
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();
        argentina.getProvincias().add(cordoba);

        Localidad cba_Capital = Localidad.builder()
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();
        cordoba.getLocalidades().add(cba_Capital);

        Domicilio domi3 = Domicilio.builder()
                .calle("Calle Cruz Conde")
                .numero(1254)
                .localidad(cba_Capital)
                .CP(5000)
                .build();
        cba_Capital.getDomicilios().add(domi3);

        Localidad villa_CP = Localidad.builder()
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();
        cordoba.getLocalidades().add(villa_CP);

        Domicilio domi4 = Domicilio.builder()
                .calle("Calle Avellaneda")
                .numero(2341)
                .localidad(villa_CP)
                .CP(5817)
                .build();
        villa_CP.getDomicilios().add(domi4);

        Sucursal sucursal1 = Sucursal.builder()
                .nombre("Sucursal Caba")
                .domicilio(domi1)
                .es_Casa_Matriz(true)
                .horarioApertura(LocalTime.of(8, 00))
                .horarioCierre(LocalTime.of(12, 30))
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .nombre("Sucursal La Plata")
                .domicilio(domi2)
                .es_Casa_Matriz(false)
                .horarioApertura(LocalTime.of(8, 30))
                .horarioCierre(LocalTime.of(20, 00))
                .build();
        Sucursal sucursal3 = Sucursal.builder()
                .nombre("Sucursal Córdoba Capital")
                .domicilio(domi3)
                .es_Casa_Matriz(true)
                .horarioApertura(LocalTime.of(8, 30))
                .horarioCierre(LocalTime.of(00, 30))
                .build();
        Sucursal sucursal4 = Sucursal.builder()
                .nombre("Sucursal Villa Carlos Paz")
                .domicilio(domi4)
                .es_Casa_Matriz(false)
                .horarioApertura(LocalTime.of(7, 30))
                .horarioCierre(LocalTime.of(21, 00))
                .build();
        Empresa empresa1 = Empresa.builder()
                .nombre("McDonald´s")
                .cuit(54112041)
                .logo("M")
                .razonSocial("S.A")
                .build();
        empresa1.getSucursales().add(sucursal1);
        empresa1.getSucursales().add(sucursal2);
        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);


        Empresa empresa2 = Empresa.builder()
                .nombre("Burguer King")
                .cuit(45715053)
                .logo("BK")
                .razonSocial("SRL")
                .build();
        empresa2.getSucursales().add(sucursal3);
        empresa2.getSucursales().add(sucursal4);

        sucursal3.setEmpresa(empresa2);//relacion bidireccional entre sucursal y empresa
        sucursal4.setEmpresa(empresa2);


        RepositorioEmpresa.save(empresa1);
        RepositorioEmpresa.save(empresa2);


        System.out.println("\nEmpresa 1: " + empresa1.getNombre());
        System.out.println(empresa1);//mostramos la empresa 1 (inciso a)
        System.out.println("\nEmpresa 2: "+ empresa2.getNombre());
        System.out.println(empresa2);//mostramos la empresa 2 (inciso a)

        System.out.println("\n");
        System.out.println(RepositorioEmpresa.findById(1L) + "\n");//buscamos la empresa 1 mediante la creacion de su ID.

        System.out.println(RepositorioEmpresa.genericFindByField("nombre", "Burguer King"));//buscamos la empresa 2 mediante el campo nombre.

        Empresa empresaActualizada = Empresa.builder()
                .nombre("Actualiazción McDonald´s")
                .razonSocial("S.A")
                .cuit(123456)
                .sucursales(empresa1.getSucursales())
                .logo("M")
                .build();

        RepositorioEmpresa.findById(1L);
        RepositorioEmpresa.genericUpdate(1L, empresaActualizada);//Actualizamos la empresa número 1.
        Optional<Empresa> verificacionAct = RepositorioEmpresa.findById(1L);
        System.out.println("\nActualización confirmada:");
        System.out.println(verificacionAct + "\n");

        RepositorioEmpresa.genericDelete(2L);
        Optional<Empresa> empresa_borrada = RepositorioEmpresa.findById(2L);
        if (empresa_borrada.isEmpty()){
            System.out.println("La empresa de id= " + empresa2.getId() + " ha sido borrda con éxito.\n");
        }

        List<Empresa> empresasTotales = RepositorioEmpresa.findAll();
        System.out.println("Las empresas restantes son las siguientes: \n" );
        for (Empresa empresas : empresasTotales){
            System.out.println(empresas);
        }
    }
}