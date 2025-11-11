import java.util.Scanner;
	public class Potencia{
		public static void main(String[]args){
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Ingresa el numero para base");
			int base = sc.nextInt();
			System.out.println("Ingresa el numero para la potencia");
			int pot = sc.nextInt();
			System.out.println("Secuencia de potencia" + base + ":");
			
			for (int i = 1; i<=pot; i++){
				int res = (int) Math.pow(base, i); //me apoye de chat gpt porque no supe agregar lo de la potencia
				System.out.println(base + "^" + i + " = " + res);
			}
	}
}
			
	
