package model;

public abstract class Cuenta {
    protected String nCuenta;
    protected String titular;
    protected double saldo;
    protected String fechaApertura;
    protected Estado estado;

    public Cuenta(String nCuenta, String titular, double saldo, String fechaApertura, Estado estado) {

        if(nCuenta.isEmpty() || titular.isEmpty() || saldo <= 0 || fechaApertura.isEmpty()){
            throw new IllegalArgumentException("No se puede dejar los atributos vacios");
        }

        this.nCuenta = nCuenta;
        this.titular = titular;
        this.saldo = saldo;
        this.fechaApertura = fechaApertura;
        this.estado = estado;
    }

    public String getnCuenta() {
        return nCuenta;
    }

    public void setnCuenta(String nCuenta) {
        this.nCuenta = nCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(String fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    //desbloquear cuenta
    public void desbloquearCuenta() {
        setEstado(Estado.ACTIVA);
        System.out.println("la cuenta ha sido exitosamente " +
                "desbloqueada, estamos agradecidos de tenerlo de " +
                "vuelta " + titular + " esperamos que su experiencia" +
                " en nuestro sistema bancario sea agradable y suficiente.");
     }

    //bloquear cuenta
    public  void bloquearCuenta(){
        setEstado(Estado.BLOQUEADA);
        System.out.println("la cuenta fue bloqueada" +
                " exitosamente, gracias por haber hecho parte" +
                " de nuestra organizacion y esperamos que en algun" +
                " momento pueda volver con nosotros.");
    }
    //depositarCuenta

    public abstract void depositarCuenta(double monto);

    //retirarCuenta

    public abstract void retirarCuenta(double monto);

   //mostrarInfo
    @Override
    public String toString() {
        return "Cuenta{" +
                "nCuenta='" + nCuenta + '\'' +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", fechaApertura='" + fechaApertura + '\'' +
                ", estado=" + estado +
                '}';
    }
}
