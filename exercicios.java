/**EXERCICIO 1 */

import java.util.Scanner;
public class Main
{
public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
String senhaCorreta = "1234";
int erros = 0;

while (erros < 3) {
   System.out.println("Digite a senha:");
   String tentativa = scanner.nextLine();
   erros = erros + 1;
   
   
   if (tentativa.equals(senhaCorreta)) {
                System.out.println("Acesso permitido");
                erros = 3;
            } else if (erros == 3) {
                System.out.println("Acesso bloqueado");
            }
   
}


}
}
/**EXERCICIO 2 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int pergunta = 0;
       
        while (true) {
            System.out.println("Gorjeta durante o turno:");
            int gorjeta = scanner.nextInt();
           
            if (gorjeta == 0){
                break;
            }
           
            soma = soma + gorjeta;
            pergunta = pergunta + 1;
        }
       
        System.out.println("Total de gorjetas: " + soma);
    }
}
/**EXERCICIO 3 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pergunta = 0;
        int permitido = 0;
        int naopermitido = 0;
       
        while (true) {
            System.out.println("Idade:");
            int idade = scanner.nextInt();
            pergunta = pergunta + 1;
           
                     
            if (idade <= -1){
                break;
            }
           
            if (idade >=16 ) {
           permitido = permitido + 1;
            } else {
           naopermitido = naopermitido + 1;
            }
        }
       
        System.out.println("Acessos permitidos: " + permitido);
        System.out.println("Acessos negados: " + naopermitido);
    }
}
/**EXERCICIO 4 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double soma = 0;
        int pergunta = 0;
       
        while (true) {
            System.out.println("Nota:");
            double nota = scanner.nextDouble();
           
              if (nota <= 0){
                break;
            }
           
            if (nota < 1 || nota > 5) {
                System.out.println("Nota de 1 a 5 ");
                continue;
            }
            soma = soma + nota;
            pergunta = pergunta + 1;
        }
       
        double mediaFinal = soma / 5;
       
        System.out.println("Média das avaliações: " + mediaFinal);
    }
}
/**EXERCICIO 5 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double soma = 0;
        int pergunta = 0;
       
        while (true) {
            System.out.println("Nota:");
            double nota = scanner.nextDouble();
           
              if (nota <= 0){
                break;
            }
           
            if (nota < 1 || nota > 5) {
                System.out.println("Nota de 1 a 5 ");
                continue;
            }
            soma = soma + nota;
            pergunta = pergunta + 1;
        }
       
        double mediaFinal = soma / 5;
       
        System.out.println("Média das avaliações: " + mediaFinal);
    }
}
/**EXERCICIO 6 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;
        int pedidos = 0;

        while (true) {
            System.out.println("Digite o valor do pedido:");
            double valor = scanner.nextDouble();

            if (valor == 0) {
                break;
            }

            if (valor < 0) {
                System.out.println("Nenhum pedido válido registrado.");
                continue;
            }

            total = total + valor;
            pedidos = pedidos[] + 1;
        }

        if (pedidos > 0) {
            System.out.println("Total vendido: " + total);
            System.out.println("Quantidade de pedidos : " + pedidos);
        } else {
            System.out.println("Nenhum pedido válido registrado.");
        }
       
        scanner.close();
    }