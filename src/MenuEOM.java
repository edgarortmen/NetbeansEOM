import java.io.*;

public class MenuEOM {

	public static void main(String args[]) throws IOException {
		BufferedReader bufEntrada = new BufferedReader(new InputStreamReader(System.in));
		int a;
		System.out.println("Hola!");
		do {
			System.out.println("Introduce un valor: ");
			a = Integer.parseInt(bufEntrada.readLine());
			switch (a) {
			case 1 -> System.out.println("Es un 1");
			case 2 -> System.out.println("Es un 2");
			case 3 -> System.out.println("Es un 3");
			case 0 -> System.out.println("salir");
			default -> System.out.println("error");
			}
		} while (a!=0);
	}


}
