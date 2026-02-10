package model;

public class CuentaCorriente extends Cuenta{

    public static final int COMISIONM = 15000;
    private double sobregiro;

    public CuentaCorriente(String nCuenta, String titular, double saldo, String fechaApertura, Estado estado, double sobregiro) {
        super(nCuenta, titular, saldo, fechaApertura, estado);
        this.sobregiro = sobregiro;
    }

    public double getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(double sobregiro) {
        this.sobregiro = sobregiro;
    }

    @Override
    public void depositarCuenta(double monto) {
      if(sobregiro > 0 ) {
          if (monto > sobregiro) {
              monto -= sobregiro;
              sobregiro = 0;
              saldo += monto;
          } else {
              sobregiro = sobregiro - monto;
          }
      } else {
          saldo += monto;
          System.out.println("se ha depositado la cantidad de: $" + monto + " de saldo a su cuenta Corriente, gracias por confiarnos sus transacciones." );
      }

    }

    @Override
    public void retirarCuenta(double monto) {
        if (sobregiro > 0) {
            if (monto >= sobregiro) {
                monto -= sobregiro;
                sobregiro = 0;
                saldo += monto;
            } else {
                sobregiro -= monto;
            }
        } else {
            saldo -= monto;
        }
    }
}
