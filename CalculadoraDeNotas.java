import java.util.Scanner;

public class CalculadoraDeNotas {
public static double calcularMedia(double n1, double n2, double n3) {
return (n1 + n2 + n3) / 3;
}

public static String verificarAprovacao(double media) {
if (media >= 7.0) {
return "Parabéns! Você foi aprovado.";
} else {
return "Infelizmente, você não foi aprovado. Continue se esforçando!";
}
}

public static void exibirResultado(String nome, double media, String status) {
System.out.println("\n--- Resultado Final ---");
System.out.printf("Aluno: %s\n", nome);
System.out.printf("Média das notas: %.2f\n", media);
System.out.println("Status: " + status);
System.out.println("----------------------\n");
}

public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.println("Bem-vindo à Calculadora de Notas!");
System.out.println("Vamos calcular a média de três alunos. Por favor, informe os dados solicitados.\n");

for (int i = 1; i <= 3; i++) {
System.out.printf("Digite o nome do aluno %d: ", i);
String nome = scanner.nextLine();

System.out.println("Agora, digite as três notas de " + nome + ":");

System.out.print("Nota 1: ");
double n1 = scanner.nextDouble();

System.out.print("Nota 2: ");
double n2 = scanner.nextDouble();

System.out.print("Nota 3: ");
double n3 = scanner.nextDouble();

scanner.nextLine();

double media = calcularMedia(n1, n2, n3);
String status = verificarAprovacao(media);

System.out.printf("\nObrigado, %s! Aqui estão suas notas:\n", nome);
System.out.printf("Nota 1: %.1f\nNota 2: %.1f\nNota 3: %.1f\n", n1, n2, n3);

exibirResultado(nome, media, status);
}
System.out.println("Muito obrigado por utilizar a Calculadora de Notas! Até a próxima.");
scanner.close();
}
}
