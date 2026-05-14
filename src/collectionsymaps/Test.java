package collectionsymaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;

public class Test {
	
	public static String[] devuelvePalabras(String cuento) {
		return CuentaCuentos.cuentoLechera()
				.replaceAll("[\\.\\,\n]", "")
				.split("\\s");
	}
	
	public static void arrayPalabras(String[] array) {
		System.out.println("Array de palabras\r\n"
				+ "=================");
		for (String palabra : array) {
			System.out.printf("[" + palabra + "]");
		}
		System.out.println("\nLista original tiene " + array.length + " palabras.\n");
	}
	
	public static void arrayListPalabras(String[] array) {
		// List<String> list = new ArrayList<>(Arrays.asList(array));
		List<String> list = Arrays.asList(array);
		System.out.println("ArrayList de palabras\r\n"
				+ "=================");
		list.stream().forEach(palabra->System.out.printf("[" + palabra + "]"));
		System.out.println("\nLista original tiene " + list.size() + " palabras.\n");
	}
	
	public static void hashSetPalabras(String[] array) {
		// HashSet<String> hashSet = new HashSet<>(Arrays.asList(array));
		HashSet<String> hashSet = new HashSet<>();
		for (String palabra : array) {
			hashSet.add(palabra);
		}
		System.out.println("HashSet de palabras\n"
				+ "===================");
		hashSet.stream().forEach(palabra->System.out.printf("[" + palabra + "]"));
		System.out.println("\nLista original tiene " + hashSet.size() + " palabras.\n");
	}
	
	public static void treeSetPalabras(String[] array) {
		TreeSet<String> treeSet = new TreeSet<>(Arrays.asList(array));
		System.out.println("TreeSet de palabras\n"
				+ "===================");
		treeSet.stream().forEach(palabra->System.out.printf("[" + palabra + "]"));
		System.out.println("\nLista original tiene " + treeSet.size() + " palabras.\n");
	}
	
	public static void mapConteoPalabras(String[] array) {
		HashSet<String> hashSet = new HashSet<>();
		List<String> list = new ArrayList<>();
		for (String palabra : array) {
			hashSet.add(palabra);
			list.add(palabra);
		}
		System.out.println("Conteo de repeticiones de palabras\n"
				+ "==================================");
		hashSet.stream().forEach(palabra->{
			Long count = list.stream().filter(string->string.equals(palabra)).count();
			System.out.printf("[%s(%d)]\n", palabra, count);
		});
	}
	
	public static void mapConteoPalabrasOrdenadas(String[] array) {
		HashSet<String> hashSet = new HashSet<>();
		List<String> list = new ArrayList<>();
		for (String palabra : array) {
			hashSet.add(palabra);
			list.add(palabra);
		}
		System.out.println("Conteo de repeticiones de palabras\n"
				+ "==================================");
		hashSet.stream().sorted(String.CASE_INSENSITIVE_ORDER).forEach(palabra->{
			Long count = list.stream().filter(string->string.equals(palabra)).count();
			System.out.printf("[%s(%d)]\n", palabra, count);
		});
	}
	
	public static void treeSetPalabrasOrdenadasInversas(String[] array) {
		TreeSet<String> treeSet = new TreeSet<>();
		List<String> list = new ArrayList<>();
		for (String palabra : array) {
			treeSet.add(palabra);
			list.add(palabra);
		}
		System.out.println("Conteo de repeticiones de palabras\n"
				+ "==================================");
		treeSet.stream().sorted(String.CASE_INSENSITIVE_ORDER).forEach(palabra->{
			Long count = list.stream().filter(string->string.equals(palabra)).count();
			System.out.printf("[%s(%d)]", palabra, count);
		});
		System.out.println("\nLista en TreeSet tiene " + treeSet.size() + " palabras.\n");
	}
	
	public static void treeSetPalabrasOrdenadasLongitud(String[] array) {
		TreeSet<String> treeSet = new TreeSet<>();
		List<String> list = new ArrayList<>();
		for (String palabra : array) {
			treeSet.add(palabra);
			list.add(palabra);
		}
		System.out.println("Conteo de repeticiones de palabras\n"
				+ "==================================");
		treeSet.stream().sorted((a,b)-> a.length() - b.length()).forEach(palabra->{
			Long count = list.stream().filter(string->string.equals(palabra)).count();
			System.out.printf("[%s(%d)]", palabra, count);
		});
		System.out.println("\nLista en TreeSet tiene " + treeSet.size() + " palabras.\n");
	}
	
	public static void main(String[] args) {
		
		String cuento = CuentaCuentos.cuentoLechera();
		
		String[] array = devuelvePalabras(cuento);
		
		arrayPalabras(array);
		
		arrayListPalabras(array);
		
		hashSetPalabras(array);
		
		treeSetPalabras(array);
		/*
		
		mapConteoPalabras(array);
		
		mapConteoPalabrasOrdenadas(array);
		
		treeSetPalabrasOrdenadasInversas(array);
		
		treeSetPalabrasOrdenadasLongitud(array);*/
	}
}
