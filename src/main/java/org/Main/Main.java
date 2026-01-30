package org.Main;

import org.service.Telusuko;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        //Bean Factory
        // ApplicationContext
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationConfig.xml");
        Telusuko t = context.getBean("telusuko", Telusuko.class); // Get bean by name and type
        t.teach(231); // Call the 'teach' method on Telusuko

        // Close the context to release resources
        ((ClassPathXmlApplicationContext)context).close();
    }
}
