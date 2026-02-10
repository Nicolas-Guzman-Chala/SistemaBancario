package model;

import org.junit.jupiter.api.Test;

import java.util.concurrent.locks.ReentrantLock;

import static org.junit.jupiter.api.Assertions.*;

class CuentaNominaTest {


    @Test
    public void comprobarSiPedroRecibeSalarioOSiSuCuentaSeConvierteEnCorriente() {

        Banco banco = new Banco("", "", "");

        Cuenta cuentaPedro = new CuentaNomina("1", "Pedro", 50000, "2/09/2026", Estado.ACTIVA, 4, 1);
        banco.registrarCuenta(cuentaPedro);
        cuentaPedro = (CuentaNomina) cuentaPedro;
        Cuenta resultado = ((CuentaNomina) cuentaPedro).revisarMeses();

        if (resultado != null) {
            banco.getListaCuentas().remove(cuentaPedro);
            banco.getListaCuentas().add(resultado);
        }

        Cuenta cuenta = banco.buscarCuenta("1");
        assertTrue(cuenta instanceof CuentaCorriente);
    }
}

