import java.util.ArrayList;
import java.util.Scanner;

public class Cuenta {
    protected String titular;
    protected String NumeroCuenta;
    protected String Contraseña;
    protected double Saldo;

    public Cuenta(String titular, String NumeroCuenta, String Contraseña, double Saldo) {
        this.titular = titular;
        this.NumeroCuenta = NumeroCuenta;
        this.Contraseña = Contraseña;
        this.Saldo = Saldo;
    }
        public void depositar(double monto) {
        Saldo += monto;
        System.out.println("Depósito exitoso. Saldo actual: $" + Saldo);
    }

    public void retirar(double Monto) {
        if (Monto <= Saldo) {
            Saldo -= Monto;
            System.out.println("Retiro exitoso. Saldo actual: $" + Saldo);
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular + " | Cuenta: " + NumeroCuenta + " | Saldo: $" + Saldo);
    }

     class CuentaAhorro extends Cuenta {
    private double interes;

    public CuentaAhorro(String titular, String NumeroCuenta, String Contraseña, double Saldo, double interes) {
        super(titular, NumeroCuenta, Contraseña, Saldo);
        this.interes = interes;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cuenta de Ahorro - Titular: " + titular + " | Saldo: $" + Saldo + " | Interés: " + interes + "%");
    }
}

public class Banco {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> Cuentas = new ArrayList<>();

        // Cuentas registradas
        Cuentas.add(new CuentaAhorro("Ana Pérez", "1001", "1234", 2000, 2.5));
        Cuentas.add(new CuentaAhorro("Luis Gómez", "1002", "abcd", 1500, 3.0));

        System.out.println("=== BIENVENIDO AL BANCO VIRTUAL ===");
        System.out.print("Ingrese su número de cuenta: ");
        String numero = sc.nextLine();
        System.out.print("Ingrese su contraseña: ");
        String pass = sc.nextLine();

        Cuenta cuentaEncontrada = null;

        // Verificar cuenta
        for (Cuenta c : Cuentas) {
            if (c.NumeroCuenta.equals(numero) && c.Contraseña.equals(pass)) {
                cuentaEncontrada = c;
                break;
            }
        }

        if (cuentaEncontrada != null) {
            System.out.println("\n¡Bienvenido, " + cuentaEncontrada.titular + "!");
            int opcion;

            do {
                System.out.println("\n¿Qué desea hacer?");
                System.out.println("1. Consultar saldo");
                System.out.println("2. Depositar dinero");
                System.out.println("3. Retirar dinero");
                System.out.println("4. Salir");
                System.out.print("Opción: ");
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        cuentaEncontrada.mostrarInfo();
                        break;
                    case 2:
                        System.out.print("Ingrese monto a depositar: ");
                        double dep = sc.nextDouble();
                        cuentaEncontrada.depositar(dep);
                        break;
                    case 3:
                        System.out.print("Ingrese monto a retirar: ");
                        double ret = sc.nextDouble();
                        cuentaEncontrada.retirar(ret);
                        break;
                    case 4:
                        System.out.println("Gracias por usar el Banco Virtual. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } while (opcion != 4);

        } else {
            System.out.println("Cuenta o contraseña incorrectas.");
        }

        sc.close();
    }
}



}



