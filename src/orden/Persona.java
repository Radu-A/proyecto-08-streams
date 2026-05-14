package orden;

public class Persona implements Comparable<Persona> {
	
	private String nombre;
	private String apellido1;
	private String apellido2;
	private int edad;
	
	public Persona(String nombre, String apellido1, String apellido2, int edad) {
		super();
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.edad = edad;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	@Override
	public String toString() {
		return String.format("%s %s, %s. %d años.", apellido1, apellido2, nombre, edad);
	}

	@Override
	public int compareTo(Persona p) {
		if(apellido1.compareTo(p.apellido1) != 0) return apellido1.compareTo(p.apellido1);
		if(apellido2.compareTo(p.apellido2) != 0)  return apellido2.compareTo(p.apellido2);
		if(nombre.compareTo(p.nombre) != 0)  return nombre.compareTo(p.nombre);
		return edad - p.edad;
	}
	
}
