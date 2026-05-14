package com.cordillera.contabilidad;

public class Auxiliar extends Empleado{
    private int horas;

    public Auxiliar(String nombre, String apellido, String dn1, int horas) {
        super(nombre, apellido, dn1);
        this.horas = horas;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    @Override
    public String realiza() {
        return "Ingresa facturas al sitema ";
    }
}
