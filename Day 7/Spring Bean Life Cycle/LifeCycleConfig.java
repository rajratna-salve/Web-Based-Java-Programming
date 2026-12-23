package example.spring.core;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class LifeCycleConfig {
	
	
	@Bean(initMethod = "customInit" ,destroyMethod = "customDestroy",value = "lifeCycle")
	@Scope("prototype")
	public LifeCycleImp getLifeCycleImpl()
	{
		return new LifeCycleImp();
	}
	
	@Bean
	public BeanPostProcessor getBeanPostProcessor() {
		
		return new BeanPostProcessorImpl() ;
	}

}
