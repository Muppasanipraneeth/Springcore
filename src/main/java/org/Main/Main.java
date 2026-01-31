package org.Main;

import org.Services.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        //Bean Factory
        // ApplicationContext
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationConfig.xml");
        Employee employee1 = context.getBean("employee", Employee.class);

        System.out.println( employee1);
        System.out.println(employee1.getEmployeeStatus());
        Employee employee2 = context.getBean("employee1", Employee.class);

        System.out.println(employee2);
        System.out.println(employee2.getEmployeeStatus());
    }
}
