package model;

import java.util.LinkedList;
import java.util.List;

public class Banco {
    private String ubicacion;
    private String nit;
    private String nombre;
    private List<Cuenta> listaCuentas;

    public Banco(String ubicacion, String nit, String nombre) {
        this.ubicacion = ubicacion;
        this.nit = nit;
        this.nombre = nombre;
        this.listaCuentas = new LinkedList<>();
    }

    public List<Cuenta> getListaCuentas() {
        return listaCuentas;
    }

    public void setListaCuentas(List<Cuenta> listaCuentas) {
        this.listaCuentas = listaCuentas;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //CRUD

    //RegistrarCuenta

    public String registrarCuenta(Cuenta cuenta){
        if(buscarCuenta(cuenta.nCuenta) == null){
            listaCuentas.add(cuenta);
            return "Cuenta registrada con exito";
        }else{
            return "Esta cuenta ya existe";
        }
    }

    //BuscarCuenta

    public Cuenta buscarCuenta(String nCuenta) {
        Cuenta cuenta = null;
        for (Cuenta c : listaCuentas) {
            if (c.nCuenta.equals(nCuenta)) {
                cuenta = c;
            }
        }
        return cuenta;
    }

    //eliminarCuenta

    public String eliminarCuenta(Cuenta cuenta){
        if(buscarCuenta(cuenta.nCuenta) != null){
            listaCuentas.remove(cuenta);
            return "Cuenta eliminada con exito";
        }else{
            return "Esta no existe";
        }
    }
}
