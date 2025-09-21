/***
 * Escribe un algoritmo que reciba dos números enteros y devuelva todos los números pares entre ellos. 
 * Los dos números enteros de entrada deben ser distintos y si son pares el algoritmo debe identificarlos como tales.
 * Crea un algoritmo que reciba un número entero positivo y calcule la suma de sus dígitos.
 */

package controladores;

public class Inicio {

	public static void main(String[] args) {
		
		//Primera parte
		int num1 = 2, num2 = 8, num3 = 25;
		
		if(num1%2==0 && num2%2==0) {
			System.out.println("Los dos numeros enteros son pares");
		}
		
		System.out.println("Lista de los numeros enteros pares entre " + num1 + " y " + num2 + ": ");
		System.out.println(num1 + 2);
		System.out.println(num2 - 2);

		//Segunda parte
		int digito1 = 2, digito2 = 5, suma;
		
		suma = digito1 + digito2;
		
		System.out.println("La suma de los digitos del numero 25 es: " + suma);
	}

}
