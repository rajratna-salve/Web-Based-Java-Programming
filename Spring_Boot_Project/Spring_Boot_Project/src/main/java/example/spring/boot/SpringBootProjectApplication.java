package example.spring.boot;

import java.util.List;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootProjectApplication {

	public static void main(String[] args) {
		ApplicationContext ctx =  
		SpringApplication.run(SpringBootProjectApplication.class, args);
		List<String> allCourses = (List<String>) ctx.getBean("courses");
		MyComponent myComp =  ctx.getBean(MyComponent.class);
		
		allCourses.stream().forEach(System.out::println);
		myComp.doWork();
	}
	
	//Configuring Beans
	@Bean("courses")
	public List<String> getCourses(){
		return List.of("Angular","React","Spring","Hibernate","AWS");
	}

}
