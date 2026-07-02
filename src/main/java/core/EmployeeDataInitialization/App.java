package core.EmployeeDataInitialization;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/application-context.xml");
        
        Employee bean = context.getBean("employee", Employee.class);
        
        bean.displayEmployee();
        
    }
}
