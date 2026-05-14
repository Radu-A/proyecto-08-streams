package proyecto08.ejercicio02;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Coche implements Comparable<Coche> {
	
	private int id;
	private String modelo;
	private double precio;
	private EstadoCoche estado;
	private static int nextid;
	
	public Coche(String modelo, double precio, EstadoCoche estado) {
		id = nextid++;
		this.modelo = modelo;
		this.precio = precio;
		this.estado = estado;
	}
	
	@Override
	public String toString() {
		return String.format("\n%d: %s, %f, %s", id, modelo, precio, estado);
	}
	
	@Override
	public int compareTo(Coche c) {
		if(this.estado.compareTo(c.estado) != 0) return this.estado.compareTo(c.estado);
		return this.modelo.compareTo(c.modelo);
	}
	
	public static void main(String[] args) {
		
		List<Coche> coches = new ArrayList<>();
		coches.add(new Coche("Toyota Corolla", 24500.00, EstadoCoche.NUEVO));
		coches.add(new Coche("Seat Ibiza", 15200.50, EstadoCoche.USADO));
		coches.add(new Coche("Ford Focus", 21000.00, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Volkswagen Golf", 28400.00, EstadoCoche.NUEVO));
		coches.add(new Coche("Renault Clio", 12500.00, EstadoCoche.USADO));
		coches.add(new Coche("Hyundai Tucson", 32000.00, EstadoCoche.NUEVO));
		coches.add(new Coche("Kia Sportage", 29500.99, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Kia Sportage", 29500.99, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Kia Sportage", 29500.99, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Kia Sportage", 29500.99, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Kia Sportage", 29500.99, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Peugeot 208", 14800.00, EstadoCoche.USADO));
		coches.add(new Coche("Dacia Sandero", 11000.00, EstadoCoche.USADO));
		coches.add(new Coche("BMW Serie 3", 45000.00, EstadoCoche.NUEVO));
		coches.add(new Coche("Audi A3", 31200.00, EstadoCoche.NUEVO));
		coches.add(new Coche("Mercedes Clase A", 35600.50, EstadoCoche.NUEVO));
		coches.add(new Coche("Nissan Qashqai", 22300.00, EstadoCoche.EN_REPARACION));
		coches.add(new Coche("Opel Corsa", 13900.00, EstadoCoche.USADO));
		coches.add(new Coche("Mazda CX-5", 33150.00, EstadoCoche.NUEVO));
		
		List<Coche> cochesFiltrados = coches.stream()
				// precio menor de 25000
				.filter(c->c.precio<25000)
				// subo el precio en 1
				.map(c->{
					c.precio+=1000;
					return c;
				})
				// dos citerios de ordenación: estado + modelo
				.sorted((a,b)->a.compareTo(b))
				// creo una lista con el resultado
				.collect(Collectors.toList());
		System.out.println(cochesFiltrados);
		
		coches.stream()
				// mando a taller a todos los coches usados
				.forEach(c->{
					if(c.estado.equals(EstadoCoche.USADO)) c.estado = EstadoCoche.EN_REPARACION;
				});
		System.out.println(cochesFiltrados);
		
		// valor total de todos los coches
		double total = coches.stream().map(c->c.precio).reduce((double) 0, (a,b)->a+b);
		System.out.println(total);
		
		// el coche más barato
		Coche masBarato = coches.stream().min((a,b)->(int)(a.precio-b.precio)).orElse(null);
		System.out.println(masBarato);
		
		// el más caro
		Coche masCaro = coches.stream().max((a,b)->(int)(a.precio-b.precio)).orElse(null);
		System.out.println(masCaro);
		
		// todos los coches
		Long numeroCoches = coches.stream().count();
		System.out.println(numeroCoches);
		
		// vamos a ver si tenemos "Mazda" en la colección
		boolean existeMarca = coches.stream().anyMatch(c->c.equals("Mazda"));
		
		// vamos a ver si todos los coches están en taller
		boolean todosTaller = coches.stream().allMatch(c->c.estado.equals(EstadoCoche.EN_REPARACION));
		
		// vamos a ver si no hay coches de más de 45000
		boolean masDe = coches.stream().noneMatch(c->c.precio>45000);
		
		// primero de la lista
		Coche primero = coches.stream().findFirst().orElse(null);
		
		// cualquiera de la lista
		Coche cualquiera = coches.stream().findAny().orElse(null);
		
		// transformar en array
		// Coche[] array = (Coche[]) coches.stream().toArray();
		
		// limpiar lista
		// antes saltar 5
		// antes imprimir
		List<Coche> listaDepurada = coches.stream().skip(5).peek(c->System.out.println(c)).distinct().toList();
		
		
	}
}
