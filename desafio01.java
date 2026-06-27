import java.util.Scanner;
public class desafio01 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Digite um número: ");
            int n1 = sc.nextInt();
            System.out.println("Digite outro número: ");
            int n2 = sc.nextInt();

            System.out.println("--- Operações Matemáticas --- ");

            int soma = n1 + n2;
            System.out.printf("Soma: %d + %d = %d\n", n1, n2, soma);
            int sub = n1 - n2;
            System.out.printf("Subtração: %d - %d = %d\n", n1, n2, sub);
            int div = n1 / n2;
            System.out.printf("Divisão: %d / %d = %d\n", n1, n2, div);
            int mult = n1 * n2;
            System.out.printf("Multiplicação: %d x %d = %d\n", n1, n2, mult);

            sc.close();
        }
    }
