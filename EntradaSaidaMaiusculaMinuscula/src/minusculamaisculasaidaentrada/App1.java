package minusculamaisculasaidaentrada;
import java.util.Scanner;

public class App1 {
	public static void main(String[] args) {
		Scanner Scan = new Scanner(System.in); 
		String frase = "";
		System.out.println("Digite uma frase: ");
		frase = Scan.nextLine();
		System.out.println(frase.toLowerCase());
		System.out.println(frase.toUpperCase());
	}

}
