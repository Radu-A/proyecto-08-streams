package streams;

public class Book {
	private String title;
	private Author author;

	public Book(Author author, String title) {		
		this.title = title;
		this.author = author;
	}

	public Author getAuthor() {
		return author;
	}
	
	public String getTitle() {
		return title;
	}
}