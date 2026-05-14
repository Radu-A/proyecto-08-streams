package proyecto08.ejercicio02;

import java.util.ArrayList;
import java.util.List;

public class Empleado {
	
	private int id;
	private String nombre;
	private String departamento;
	private double salario;
	private static int nextid;
	
	public Empleado(String nombre, String departamento, double salario) {
		this.id = nextid++;
		this.nombre = nombre;
		this.departamento = departamento;
		this.salario = salario;
	}
	
	@Override
	public String toString() {
		return String.format("\n%d: %s, %s, %f", id, nombre, departamento, salario);
	}

	public static void main(String[] args) {
		
		List<Empleado> empleados = new ArrayList<>();
		empleados.add(new Empleado("Ana García Torres", "Ventas", 2100.50));
		empleados.add(new Empleado("Carlos Mendoza Ruiz", "Ventas", 1950.00));
		empleados.add(new Empleado("Elena Rodríguez Sanz", "Ventas", 2200.00));
		empleados.add(new Empleado("Javier López Castro", "IT", 3500.00));
		empleados.add(new Empleado("Sofía Martínez León", "IT", 3200.75));
		empleados.add(new Empleado("Ricardo Peña Nieto", "IT", 2800.00));
		empleados.add(new Empleado("Lucía Fernández Jara", "Marketing", 2400.00));
		empleados.add(new Empleado("Diego Torres Vila", "Marketing", 2350.25));
		empleados.add(new Empleado("Marta Ortiz Soler", "Marketing", 2600.00));
		empleados.add(new Empleado("Andrés Silva Pardo", "RRHH", 2100.00));
		empleados.add(new Empleado("Beatriz Luna Méndez", "RRHH", 2150.80));
		empleados.add(new Empleado("Jorge Rivas Cano", "Finanzas", 3100.00));
		empleados.add(new Empleado("Isabel Guerra Paz", "Finanzas", 2950.40));
		empleados.add(new Empleado("Fernando Soto Mesa", "Logística", 1850.00));
		empleados.add(new Empleado("Raquel Blanco Gil", "Logística", 1900.20));
		
		List<Empleado> listaFiltrada = empleados.stream()
			.filter(e->e.departamento.equals("Ventas"))
			.map(e->{
				Empleado n = new Empleado(e.nombre.toUpperCase(), e.departamento, e.salario);
				return n;
			})
			.sorted((a,b)->(int)b.salario-(int)a.salario)
			.toList();
		
		System.out.println(listaFiltrada);
	}
}
