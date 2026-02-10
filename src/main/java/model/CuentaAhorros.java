package model;

public class CuentaAhorros extends Cuenta{

    public static final double TASAINTERES = 0.036;

    public CuentaAhorros(String nCuenta, String titular, double saldo, String fechaApertura, Estado estado) {
        super(nCuenta, titular, saldo, fechaApertura, estado);
    }

    @Override
    public void depositarCuenta(double monto) {
        saldo = saldo + monto;
        System.out.println("se ha depositado la cantidad de: $" + monto + " de saldo a su cuenta de ahorros, gracias por confiarnos sus transacciones." );
    }

    @Override
        public void retirarCuenta(double monto) {
            if ((saldo - monto) <= 100000){
                throw new IllegalArgumentException("lamentablemente en el actual tiempo no se puede realizar esta transaccion debido a que su cuenta carece de saldo suficiente para realizarla, esto debido a que nuestra politica nos impide realizar retiros que sobrepasen los 100000 minimos que tiene que contener una cuenta de ahorros como lo decia en las condiciones de la cuenta al momento de crearla, agradecemos su comprension.   ");
            } else {
                saldo = (saldo - monto) - (saldo * TASAINTERES);
            }
    }
}
