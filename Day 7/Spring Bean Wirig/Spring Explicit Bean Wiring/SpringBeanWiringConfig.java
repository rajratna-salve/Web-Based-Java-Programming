package example.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SpringBeanWiringConfig {
	@Bean("address")
	public Address getAddress() {
		return new Address("Mumbai",422003);
		
	}
	
	@Bean("anotherAddress")
	public Address getAnotherAddress() {
		return new Address("New Delhi",411005);
		
	}
	
	@Bean("customer")
	public Customer getCustomer() {
		
		Customer cst =new Customer();
		cst.setId("C!");
		cst.setName("Raj");
		cst.setPermanentAddress(getAnotherAddress());
		return cst;
	}

}
