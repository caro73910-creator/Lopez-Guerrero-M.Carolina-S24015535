import java.util.Scanner;
	public class TrianguloFloyd{
		public static void main(String[]args){
			Scanner sc = new Scanner(System.in);
			System.out.println("Ingresa un numero para la altura del triangulo");
			int n = sc.nextInt();
			int numero=1;
			System.out.println("El triangulo de Floyd es el siguiente:");
			for (int i = 1; i<=n; i++){
				for (int j=1; j<=i; j++){
				System.out.print(numero + " ");
				numero++;
			}
			System.out.println();
		}
	}
}