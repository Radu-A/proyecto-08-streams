package proyecto08.ejercicio00;

import java.util.ArrayList;
import java.util.List;

public class CalculosConEnteros {
	
	public int cuadrado(int n) {
		return n * n;
	}
	
	public int cubo(int n) {
		return (int)Math.pow(n, 3);
	}
	
	public int doble(int n) {
		return 2 * n;
	}
	
	public int triple(int n) {
		return 3 * n;
	}
	
	public int polinomio(int n) {
		return 5*n*n*n + 7*n*n + 9;
	}
	
	public int polinomioVariable(int n, int a, int b, int c) {
		return a*n^3 + b*n^2 + c;
	}
	
	public static int sumaFlexible(int[] a, EntraEnteroSaleBoolean filtro) {
		int sum = 0;
		for (int n : a) {
			if (filtro.compara(n)) sum=+n;
		};
		return sum;
	}
	
	public static void main(String[] args) {
		
		EntraEnteroSaleEntero cuadrado = (int n) -> {return n * n;};
		System.out.println(cuadrado.opera(2));
		
		EntraEnteroSaleEntero cuadruple = (int n) ->  {return 4 * n;};
		System.out.println(cuadruple.opera(2));
		
		EntranCuatroEnterosSaleUnEntero polinomio = (int n, int a, int b, int c) -> {return a*n*n*n + b*n*n + c;};
		System.out.println(polinomio.opera(4, 2, 3, 4));
		
		EntraEnteroSaleDouble mitad = (int n) -> {return n / 2.0;};
		System.out.println(mitad.opera(1));
		EntraEnteroSaleDouble cuarto = (int n) -> {return n / 4.0;};
		System.out.println(cuarto.opera(1));
		EntraEnteroSaleDouble decimo = (int n) -> {return n / 10.0;};
		System.out.println(decimo.opera(1));
		EntraEnteroSaleDouble2 nesima = (int n, int p) -> {return n/(double)p;};
		System.out.println(nesima.opera(1, 20));
		
		EntraArraySaleEntero suma = (int[] a) -> {
			int sum = 0;
			for (int n : a) {
				sum=+n;
			};
			return sum;
		};
		
		EntraArraySaleEntero sumaPares = (int[] a) -> {
			int sum = 0;
			for (int n : a) {
				if (n%2 == 0) sum=+n;
			};
			return sum;
		};
		
		EntraArraySaleEntero sumaImpares = (int[] a) -> {
			int sum = 0;
			for (int n : a) {
				if (n%2 != 0) sum=+n;
			};
			return sum;
		};
		
		EntraArraySaleEntero sumaPositivos = (int[] a) -> {
			int sum = 0;
			for (int n : a) {
				if (n >= 0) sum=+n;
			};
			return sum;
		};
		
		EntraArraySaleEntero sumaNegativos = (int[] a) -> {
			int sum = 0;
			for (int n : a) {
				if (n < 0) sum=+n;
			};
			return sum;
		};
		
		EntraArraySaleEntero mayoresCien = (int[] a) -> {
			int sum = 0;
			for (int n : a) {
				if (n > 100) sum=+n;
			};
			return sum;
		};
		
		
		sumaFlexible(new int[] {1, 2, 2, 2, 3}, (int x) -> {
			return x % 2 == 0;
		});
		
		List<Integer> numeros = new ArrayList<>();
		numeros.add(1);
		numeros.add(2);
		numeros.add(3);
		numeros.add(4);
		numeros.add(5);
		
		numeros.removeIf((Integer n)->{
			return n % 2 == 0;
		});
		
		System.out.println(numeros);
		
	}
}
