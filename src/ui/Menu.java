package ui;

import java.util.Scanner;
import operacoes.Operacoes;

public class Menu {
    private final Scanner sc;

    public Menu() {
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.print("Digite um número: ");
        double a = sc.nextDouble();

        System.out.print("Digite outro número: ");
        double b = sc.nextDouble();

        char op;
        do {
            System.out.println("[+]-Somar\n[-]-Subtrair\n[*]-Multiplicar\n[/]-Dividir\n[s]-Sair");
            op = sc.next().charAt(0);

            switch (op) {
                case '+' -> System.out.println(Operacoes.somar(a, b));
                case '-' -> System.out.println(Operacoes.subtrair(a, b));
                case '*' -> System.out.println(Operacoes.multiplicar(a, b));
                case '/' -> {
                    double resultado = Operacoes.dividir(a, b);
                    if (!Double.isNaN(resultado)) {
                        System.out.println(resultado);
                    }
                }
                case 's' -> System.out.println("Saindo...");
                default -> System.out.println("Operação Inválida!");
            }
        } while (op != 's');

        sc.close();
    }
}
