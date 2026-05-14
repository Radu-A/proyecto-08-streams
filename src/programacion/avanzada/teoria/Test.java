package programacion.avanzada.teoria;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

public class Test {

	public static void main(String[] args) {
		
		// 1. () → "Hola Mundo"
		Supplier<String> lambda1a = () -> "Hola Mundo!";
		Supplier<String> lambda1b = () -> {
			return "Hola Mundo!";
		};
		
		// 2. (a, b) → a + b
		BinaryOperator<Integer> lambda2a = (a, b) -> a + b;
		BinaryOperator<Integer> lambda2b = (Integer a, Integer b) -> {
			return a + b;
		};
		
		// 3. str → str.length() > 5
		Function<String, Boolean> lambda3a = (str) -> str.length() > 5;
		Function<String, Boolean> lambda3b = (String str) -> {
			return str.length() > 5;
		};
		
		// 4. (x, y) → x.compareTo(y)
		BiFunction<String, String, Integer> lambda4a = (x, y) -> x.compareTo(y);
		BiFunction<String, String, Integer> lambda4b = (String x, String y) -> {
			return x.compareTo(y);
		};
		
		// 5. lista -> lista.isEmpty()
		Function<List<String>, Boolean> lambda5a = (lista) -> lista.isEmpty();
		Function<List<String>, Boolean> lambda5b = (List<String> lista) -> {
			return lista.isEmpty();
		};
	}

}
