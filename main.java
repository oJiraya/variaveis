import java.util.Scanner;

public class main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, Digite o Seu Nome Completo:");
        String nome = scanner.nextLine();

        System.out.println("Digite o Seu CPF:");
        String cpf = scanner.nextLine();

        System.out.println("Digite a Sua Idade:");
        int idade = scanner.nextInt();

        System.out.println("Digite o Seu Peso:");
        int peso = scanner.nextInt();

        System.out.println("Digite a Sua Altura:");
        double altura = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Por Fim, Digite o Seu Estado Civil:");
        String estado = scanner.nextLine();

        scanner.close();

        System.out.println("O seu Nome é "+ nome +", o seu CPF é "+ cpf +", a sua Idade é "+ idade +", seu Peso é "+ peso +", a sua Altura é "+ altura +" e seu Estado Civil é "+ estado +".");
        System.out.println();
    }
}
