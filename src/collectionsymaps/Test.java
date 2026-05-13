package collectionsymaps;

import java.util.ArrayList;
import java.util.List;

public class Test {
	
	public static String[] devuelvePalabras(String cuento) {
		return CuentaCuentos.cuentoLechera()
				.replaceAll("\\.", "")
				.replaceAll("\\,", "")
				.replaceAll("\\n", "")
				.split("\\s");
	}
	
	public static void arrayPalabras(String[] strArr) {
		System.out.println("Array de palabras\r\n"
				+ "=================\\n");
		for (String string : strArr) {
			System.out.printf("[" + string + "]");
		}
		System.out.println("Lista original tiene " + strArr.length + " palabras.");
	}
	
	public static void arrayListPalabras(String[] strArr) {
		List<String> list = new ArrayList<>();
		for (String string : list) {
			list.add(string);
		}
		System.out.println("Array de palabras\r\n"
				+ "=================\\n");
	}
	
	public static void main(String[] args) {
		
		String cuento = CuentaCuentos.cuentoLechera();
		
		String[] strArr = devuelvePalabras(cuento);
		
		arrayPalabras(strArr);
		
		
	}
}
