
package example.spring.core;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanLifeCycleMain {

    public static void main(String[] args) {

        ConfigurableApplicationContext ctx =
                new AnnotationConfigApplicationContext(LifeCycleConfig.class);

        System.out.println("ApplicationContext ID from Main:" + ctx.getId());

        LifeCycleImp impl =
                (LifeCycleImp) ctx.getBean("lifeCycle");
        
        LifeCycleImp impl2 =
                (LifeCycleImp) ctx.getBean("lifeCycle");
        
        System.out.println("Same? "+(impl == impl2));

        impl.doWork();

        ctx.close();

    }
}
