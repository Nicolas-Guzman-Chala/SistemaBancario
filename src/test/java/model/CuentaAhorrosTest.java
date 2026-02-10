package model;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorrosTest {

    @Test
    void comprobarSiMariaPuedeRetirarAhorro(){
        Banco banco = new Banco ("", "", "");
        Cuenta cuentaMaria = new CuentaAhorros("1", "maria", 500000, "2/09/2026", Estado.ACTIVA );
        banco.registrarCuenta(cuentaMaria);

        assertThrows(IllegalArgumentException.class, ()-> {
            cuentaMaria.retirarCuenta(450000);
        });
    }

    
    /**
     * testea si la transaccion se puede o no realizar si el monto solicitado sobrepasa el minimo de la cuenta
     * revisa que el saldo no cambie si no se realiza la transaccion
     *revisa que la cuenta no se desactive
     */
    @Test
void testNuevo() {
    Banco banco = new Banco("","","");
    Cuenta cuentaAna = new CuentaAhorros("2", "Ana", 300000, "2/09/2026", Estado.ACTIVA);
    banco.registrarCuenta(cuentaAna);
    assertThrows(IllegalArgumentException.class, ()->{
        cuentaAna.retirarCuenta(250000);
    });
    assertTrue(cuentaAna.getSaldo() == 300000);
    assertEquals(Estado.ACTIVA, cuentaAna.getEstado());
    }

//Situación inicial:
//Ana tiene una cuenta de ahorros con un saldo de $300.000 y un saldo mínimo permitido de $100.000.
//
//Acción:
//Ana intenta retirar $250.000 de su cuenta.
//
//Condiciones a verificar:
//
//El retiro debe ser rechazado, ya que el saldo resultante sería $50.000, menor al saldo mínimo permitido.
//
//no debe cambiar y  debe permanecer en $300.000.
//
//
//El estado de la cuenta se mantiene activa.

    }
