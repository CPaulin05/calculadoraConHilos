public class OperacionThread extends Thread {
    String tipoOperacion;
    double num1;
    double num2;
    double resultado;
    String error;

    public void metodoOperacion(String tipoOperacion, double num1, double num2) {
        this.tipoOperacion = tipoOperacion;
        this.num1 = num1;
        this.num2 = num2;
    }

    @Override
    public void run() {
        try {
            switch (tipoOperacion) {
                case "SUMA":
                    resultado = num1 + num2;
                    break;
                case "RESTA":
                    resultado = num1 - num2;
                    break;
                case "MULTIPLICACION":
                    resultado = num1 * num2;
                    break;
                case "DIVISION":
                    if (num2 == 0) {
                        throw new ArithmeticException("No se puede dividir entre cero");
                    }
                    resultado = num1 / num2;
                    break;
                default:
                    throw new IllegalArgumentException("Operación desconocida: " + tipoOperacion);
            }
            System.out.println(getName() + " Resultado: " + resultado);
        } catch (ArithmeticException | IllegalArgumentException e) {
            error = e.getMessage();
            System.out.println(getName() + " Error: " + error);
        }
    }
}
