package example.hibernate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //Marks this class as an entity class
@Table(name = "ReadingBook_Master")
public class ReadingBook {
	@Id
	@Column(name = "book_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer bookId;
	@Column(name = "book_title", length = 30)
	private String title;
	@Column(name = "book_author", length = 30)
	private String author;
	@Column(name = "book_price")
	private float price;
	public ReadingBook() {
		// TODO Auto-generated constructor stub
	}
	public ReadingBook(Integer bookId, String title, String author, float price) {
		super();
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.price = price;
	}
	public Integer getBookId() {
		return bookId;
	}
	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "ReadingBook [bookId=" + bookId + ", title=" + title + ", author=" + author + ", price=" + price + "]";
	}
	

}
