package com.cordillera.sistemas;

import com.cordillera.contabilidad.Empleado;

public class Programador extends Empleado {
    private String lenguaje;

    public Programador(String nombre, String apellido, String dn1, String lenguaje) {
        super(nombre, apellido, dn1);
        this.lenguaje = lenguaje;
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }

    @Override
    public String realiza() {
        return "Progama en : "+ this.lenguaje+" con cloude";
    }
}
