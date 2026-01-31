package org.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        //Bean Factory
        // ApplicationContext
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationConfig.xml");

        System.out.println("Spring context initialized successfully using Java configuration.");

        // You can now get your beans like this:
        // Doa doa = container.getBean("doa", Doa.class);
        // doa.Doa(); // Note: Method names should start with a lowercase letter by convention
    }
}
