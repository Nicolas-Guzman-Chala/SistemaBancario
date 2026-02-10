package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BancoTest {
    /**
     * este test determina si se elimina correctamente una cuenta de la lista de cuentas del banco
     */
    @Test
    void eliminacionCorrecta(){
        Banco banco = new Banco("","","");
        Cuenta cuentaAna = new CuentaAhorros("2", "Ana", 300000, "2/09/2026", Estado.ACTIVA);
        Cuenta cuentaRhinedottir = new CuentaCorriente("3", "Rhinedottir", 300000, "2/09/2026", Estado.ACTIVA, 0 );
        banco.registrarCuenta(cuentaAna);
        banco.registrarCuenta(cuentaRhinedottir);
        banco.eliminarCuenta(cuentaAna);
        int tamano =  banco.getListaCuentas().size();
        assertEquals (1, tamano);
    }
}