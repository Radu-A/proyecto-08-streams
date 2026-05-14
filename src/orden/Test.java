package orden;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Test {
	
	public static void main(String[] args) {
		List<String> ciudades = new ArrayList<>();
		ciudades.add("Madrid");
		ciudades.add("Sevilla");
		ciudades.add("Barcelona");
		ciudades.add("Jerez");
		/*
		List<String> ciudadesCopia = new ArrayList<>(ciudades);
		System.out.println(ciudades);
		ciudades.sort(null);
		System.out.println(ciudades);
		System.out.println(ciudadesCopia);
		*/
		List<Persona> personas = new ArrayList<>();
		personas.add(new Persona("Ana", "García", "Torres", 28));
		personas.add(new Persona("Carlos", "Mendoza", "Ruiz", 42));
		personas.add(new Persona("Ana", "García", "Ruiz", 42));
		personas.add(new Persona("Elena", "Rodríguez", "Sanz", 31));
		personas.add(new Persona("Javier", "López", "Castro", 25));
		personas.add(new Persona("Elena", "López", "Sanz", 25));
		personas.add(new Persona("Sofía", "Martínez", "León", 25));
		personas.add(new Persona("Sofía", "Martínez", "León", 39));
		
		Comparator<Persona> porNombre = (a,b)->a.getNombre().compareTo(b.getNombre());
		personas.stream()
			.sorted((a,b)->a.getNombre().compareTo(b.getNombre()))
			.forEach(p->System.out.println(p));
	}
}
