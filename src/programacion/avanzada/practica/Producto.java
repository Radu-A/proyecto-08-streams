package programacion.avanzada.practica;

import java.util.Random;

public class Producto {
	
	private int id;
	private String nombre;
	private CategoriaProducto categoria;
	private String fabricante;
	private short añoLanzamiento;
	private double precio;
	
	private static int nextId;
	private String[] productos = {
		    "Smartphone Samsung Galaxy",
		    "Leche Entera 1L",
		    "Sofa de 3 Cuerpos",
		    "Zapatillas de Running",
		    "Camiseta de Algodón",
		    "Set de Maquillaje Profesional",
		    "LEGO Star Wars Millennium Falcon",
		    "Novela 'Cien Años de Soledad'",
		    "Aceite para Motor 5W-30",
		    "Alimento para Perro Adulto 10kg"
		};
	private String[] fabricantes = {
		    "Samsung",
		    "Nestlé",
		    "IKEA",
		    "Nike",
		    "Adidas",
		    "L'Oréal",
		    "LEGO",
		    "Penguin Random House",
		    "Castrol",
		    "Purina"
		};
	
	
	public Producto() {
		Random r = new Random();
		id = nextId++;
		nombre = productos[r.nextInt(productos.length)];
		categoria = CategoriaProducto.values()[0];
	}
	
	
}
