package example.spring.core;

public class LifeCycleImpl {
	
	public void doWork() {
		
		System.out.println("LifeCycleImpl is Working...");
		
	}

}
package example.spring.core;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class LifeCycleImp implements BeanNameAware, ApplicationContextAware, InitializingBean, DisposableBean
{
	public void doWork() 
	{
		System.out.println("LifeCycleImp1 works...");
	}

	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Inside destroy()");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Inside afterPropertiesSet()");
		
	}

	@Override
	public void setApplicationContext(ApplicationContext appCtx) throws BeansException {
		// TODO Auto-generated method stub
		System.out.println("Application Context ID from bean:" + appCtx.getId());
		
	}

	@Override
	public void setBeanName(String name) {
		// TODO Auto-generated method stub
		System.out.println("Bean ID: " + name);
	}
	
	public void customInit() {
		System.out.println("Inside customInit()");
	}
	
	public void customDestroy() {
		System.out.println("Inside customDestroy()");
	}
	@PostConstruct
	public void postConstruct() {
		System.out.println("Inside postConstruct()");
	}
	@PreDestroy
	public void preDestroy() {
		System.out.println("Inside preDestroy()");
	}
}