package org.Main;

import org.service.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        //Bean Factory
        // ApplicationContext
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationConfig.xml");
        Employee emp = context.getBean( Employee.class);
        System.out.println(emp.getFirstName());
        System.out.println(emp.toString());
        System.out.println("*****");
        Employee emp1 = context.getBean("emp1",Employee.class);
        System.out.println(emp1.getFirstName());
        System.out.println(emp1.toString());

    }
}
