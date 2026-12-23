package example.spring.core;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = {"another","last","example"})
public class SpringPureAnnotationConfig {
	
	//Bean declaration using @Bean if any...

}
