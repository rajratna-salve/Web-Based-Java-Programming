package example.spring.core;

public class Book {
	private String title;
	private String auther;

	public Book() {
		
	}

	public Book(String title, String auther) {
		super();
		this.title = title;
		this.auther = auther;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuther() {
		return auther;
	}

	public void setAuther(String auther) {
		this.auther = auther;
	}

	@Override
	public String toString() {
		
		return "Book [title=" + title + ", auther=" + auther + "]";
	}
	
	

}
