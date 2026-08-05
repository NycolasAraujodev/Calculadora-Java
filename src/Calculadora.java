import java.util.Scanner;
public class Calculadora {
    public static double somar(double a, double b) {
        return a + b;
    }

    public static double subtrair(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Não é possível realizar a operação!");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double a = sc.nextDouble();

        System.out.print("Digite outro número: ");
        double b = sc.nextDouble();

        char op;

        do {
            System.out.println("[+]-Somar\n[-]-Subtrair\n[*]-Multiplicar\n[/]-Dividir\n[s]-Sair");
            op = sc.next().charAt(0);

            switch (op) {
                case '+' -> System.out.println(somar(a, b) + "");

                case '-' -> System.out.println(subtrair(a, b) + "");

                case '*' -> System.out.println(multiplicar(a, b) + "");

                case '/' -> {
                    double resultado = dividir(a, b);
                    if (!Double.isNaN(resultado)) {
                        System.out.println(resultado + "");
                    }
                }
                case 's' -> System.out.println("Saindo...");

                default -> System.out.println("Operação Inválida!");
            }
        } while(op != 's');







    }
}
