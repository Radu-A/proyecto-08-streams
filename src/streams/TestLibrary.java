package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestLibrary {
	public static void main(String[] args) {
		
        // 5 autores
        Author austen    = new Author(Gender.FEMALE, "Jane",      "Austen", 53);
        Author tolkien   = new Author(Gender.MALE,   "J.R.R.",    "Tolkien", 72);
        Author garcia    = new Author(Gender.MALE,   "Gabriel",   "García Márquez", 91);
        Author rowling   = new Author(Gender.FEMALE, "J.K.",      "Rowling", 62);
        Author cervantes = new Author(Gender.MALE,   "Miguel de", "Cervantes", 49);

        // Lista de autores
        List<Author> autores = new ArrayList<>();
        autores.add(austen);
        autores.add(tolkien);
        autores.add(garcia);
        autores.add(rowling);
        autores.add(cervantes);

        // 10 libros
        List<Book> library = new ArrayList<>();
        library.add(new Book(austen,    "Orgullo y Prejuicio")); 
        library.add(new Book(austen,    "Emma")); 
        library.add(new Book(tolkien,   "El Señor de los Anillos"));  
        library.add(new Book(tolkien,   "El Hobbit")); 
        library.add(new Book(garcia,    "Cien Años de Soledad")); 
        library.add(new Book(garcia,    "El Amor en los Tiempos del Cólera"));  
        library.add(new Book(rowling,   "Harry Potter y la Piedra Filosofal"));  
        library.add(new Book(rowling,   "Harry Potter y la Cámara Secreta"));  
        library.add(new Book(cervantes, "Don Quijote (Parte I)"));  
        library.add(new Book(cervantes, "Don Quijote (Parte I)")); 
        
        List<String> apellidos = library.stream()
        		.map(b->b.getAuthor())
        		.filter(a->a.getAge() >= 50)
        		.distinct()
        		.peek(a->System.out.println("-" + a))
        		.limit(2)
        		//.peek(a->System.out.println("+" + a))
        		.map(a->a.getSurname())
        		.map(s->s.toUpperCase())
        		.collect(Collectors.toList());
        
        System.out.println(apellidos);
        
        Integer sum = library.stream()
        	.map(Book::getAuthor)
        	.filter(a->a.getGender()==Gender.FEMALE)
        	.map(Author::getAge)
        	.peek(a->System.out.println(a))
        	.filter(a->a>53)
        	.reduce(0, Integer::sum);
        
        System.out.println(sum);
	}
}
