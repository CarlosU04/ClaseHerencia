package com.cordillera.contabilidad;

public class Contador extends Empleado{
    private String codigo;

    public Contador(String nombre, String apellido, String dn1, String codigo) {
        super(nombre, apellido, dn1);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String realiza() {
        return "Realiza los balances contables";
    }
}
