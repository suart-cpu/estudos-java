import java.util.Scanner;


public class Calculadora {
	public static void main(String[] args) {
	Scanner leitor =new Scanner(System.in);
	
	System.out.print("Digite o primeiro numero: ");
	double n1 = leitor.nextDouble();

	System.out.print("Digite o segundo numero: ");
	double n2 = leitor.nextDouble();

	System.out.println("Soma: " + (n1 + n2));
	leitor.close();
	
	}
}
