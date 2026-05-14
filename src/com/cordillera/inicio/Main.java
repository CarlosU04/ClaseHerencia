package com.cordillera.inicio;

import com.cordillera.contabilidad.Contador;
import com.cordillera.sistemas.AdministradorBD;
import com.cordillera.sistemas.Programador;

public class Main {
    static void main() {
        Contador contador = new Contador("Juan","Perez","12tg","001");
        System.out.println("contador = " + contador.realiza());

        Programador p1 = new Programador("Juan","Perez","12tg","C#");
        System.out.println("Datos del programador");
        System.out.println("Nombre = " + p1.getNombre());
        System.out.println("Apellido = " + p1.getApellido());
        System.out.println("Dni = " + p1.getDn1());
        System.out.println("Actividad " + p1.realiza());

        AdministradorBD a1 = new AdministradorBD("Pepito","Runa","2135g","Oracle");
        System.out.println("a1.getNombre() = " + a1.getNombre());
        System.out.println("a1.getApellido() = " + a1.getApellido());
        System.out.println("a1.getDn1() = " + a1.getDn1());
        System.out.println("a1.realiza() = " + a1.realiza());
    }
}
