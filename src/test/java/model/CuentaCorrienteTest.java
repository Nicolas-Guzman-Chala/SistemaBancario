package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaCorrienteTest {

    //Juan tiene: Saldo $50,000 | Límite sobregiro $500,000
    //Quiere retirar: $400,000
    @Test
    void comprobarSiJuanTieneSaldoSuficienteParaElRetiro(){
        Banco banco = new Banco("", "", "");
        Cuenta cuentaJuan = new CuentaCorriente("1", "juan", 50000, "2/09/2026", Estado.ACTIVA, 0 );
        banco.registrarCuenta(cuentaJuan);
        cuentaJuan.retirarCuenta(400000);

        assertTrue(((CuentaCorriente) cuentaJuan).getSobregiro() <= 500000);
    }

    /**
     * este test comprueba de que si se convierta el saldo a 0
     */
    @Test
    void saldo(){
     Banco banco = new Banco("", "", "");
     Cuenta cuentaNicole = new CuentaCorriente("1", "nicole", 50000, "2/09/2026", Estado.ACTIVA, 0 );
 banco.registrarCuenta(cuentaNicole);
 cuentaNicole.retirarCuenta(450000);
 assertEquals(0, cuentaNicole.getSaldo());
    }
}