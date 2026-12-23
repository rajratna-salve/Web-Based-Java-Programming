package example.spring.core;

import org.springframework.stereotype.Component;

@Component      //Marks this class as a component so spring can manage it.
public class ManagedComponent {
	
	public void doWork() {
		
		System.out.println("Maanged Component works...");
		
	}

}
