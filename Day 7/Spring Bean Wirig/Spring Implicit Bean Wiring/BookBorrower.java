package example.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class BookBorrower {
	private int borrowerId;
	private String name;
	private String returnDate;
	
	@Autowired(required = false)///Asks Spring to auto-wire this property
	@Qualifier("anotherBook")
	private Book currentBook;

	public BookBorrower() {
		// TODO Auto-generated constructor stub
	}

	public BookBorrower(int borrowerId, String name, String returnDate, Book currentBook) {
		super();
		this.borrowerId = borrowerId;
		this.name = name;
		this.returnDate = returnDate;
		this.currentBook = currentBook;
	}

	public int getId() {
		return borrowerId;
	}

	public void setId(int id) {
		borrowerId = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	public Book getCurrentBook() {
		return currentBook;
	}

	public void setCurrentBook(Book currentBook) {
		this.currentBook = currentBook;
	}

	@Override
	public String toString() {
		return "BookBorrower [Id=" + borrowerId + ", name=" + name + ", returnDate=" + returnDate + ", currentBook="
				+ currentBook + "]";
	}
	

}
