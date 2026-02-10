package model;


public class CuentaNomina extends Cuenta{

    private int contadorMeses;
    private int contadorMesesSalarios;
    public static final double COMISION = 8000;


    public CuentaNomina(String nCuenta, String titular, double saldo, String fechaApertura, Estado estado, int contadorMeses, int contadorMesesSalarios) {
        super(nCuenta, titular, saldo, fechaApertura, estado);
        this.contadorMeses = contadorMeses;
        this.contadorMesesSalarios = contadorMesesSalarios;
    }

    public int getContadorMesesSalarios() {
        return contadorMesesSalarios;
    }

    public void setContadorMesesSalarios(int contadorMesesSalarios) {
        this.contadorMesesSalarios = contadorMesesSalarios;
    }

    public int getContadorMeses() {
        return contadorMeses;
    }

    public void setContadorMeses(int contadorMeses) {
        this.contadorMeses = contadorMeses;
    }

    @Override
    public void depositarCuenta(double monto) {
        if (monto > 0) {
            saldo = saldo + monto;
            contadorMeses += 1;
            revisarMeses();
            System.out.println("Depósito realizado Monto: $" + monto);
        } else {
            saldo = saldo + monto - COMISION;
            System.out.println("Depósito realizado Monto: $" + monto);
        }
    }

    public Cuenta revisarMeses() {
        if (contadorMeses >= 3 && contadorMesesSalarios >= 3) {
            contadorMesesSalarios = 0;
            contadorMeses = 0;
            return null;
        }
        else if (contadorMeses >= 3 && contadorMesesSalarios < 3) {
            return new CuentaCorriente(
                    nCuenta, titular, saldo, fechaApertura, estado, 0
            );
        }
        return null;
    }

    @Override
    public void retirarCuenta(double monto) {
        if(monto >= saldo){
            throw new IllegalArgumentException("No se puede retirar una cantidad superior al saldo");
        }else{
            saldo = saldo - monto;
            System.out.println("Retiro realizado Monto: $" + monto);
        }
    }

    public void recibirSaldo(double monto){
        if(monto > 0){
            saldo = saldo + monto;
            contadorMesesSalarios += 1;
        }
    }
    
}






