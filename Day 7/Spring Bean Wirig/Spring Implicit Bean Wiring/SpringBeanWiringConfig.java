package example.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


@Configuration
public class SpringBeanWiringConfig {

	@Bean("book")
	@Primary
	public Book getBook() {
		return new Book("Suuny Days","Sunil Gavaskar");
		
	}
	
	@Bean("anotherBook")
	public Book getAnotherBook() {
		return new Book("Playing it in my way","Sachin Tendulkar");
		
	}
	
	@Bean("borrower")
	public BookBorrower getBookBorrower() {
		
		BookBorrower borrower =new BookBorrower();
		borrower.setId(1);
		borrower.setName("Rajratna Salve");
		borrower.setReturnDate("31-Dec-2026");
		
		return borrower;

	}

}
