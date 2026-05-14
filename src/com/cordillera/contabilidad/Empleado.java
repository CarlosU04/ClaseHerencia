package com.cordillera.contabilidad;

public class Empleado {
    private String nombre;
    private String apellido;
    private String dn1;

    public Empleado(String nombre, String apellido, String dn1) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dn1 = dn1;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDn1() {
        return dn1;
    }

    public void setDn1(String dn1) {
        this.dn1 = dn1;
    }

    public String realiza(){
        return "Trabaja en la empresa xy";
   }
}
