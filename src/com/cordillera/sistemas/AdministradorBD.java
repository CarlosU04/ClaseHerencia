package com.cordillera.sistemas;

import com.cordillera.contabilidad.Empleado;

public class AdministradorBD extends Empleado {
    private String datos;

    public AdministradorBD(String nombre, String apellido, String dn1, String datos) {
        super(nombre, apellido, dn1);
        this.datos = datos;
    }

    public String getDatos() {
        return datos;
    }

    public void setDatos(String datos) {
        this.datos = datos;
    }

    @Override
    public String realiza() {
        return super.realiza()+"Realiza la base de datos en : " +this.datos;
    }
}
