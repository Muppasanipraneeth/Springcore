package org.Services;

public class Employee {
    private String name;
    private Integer age;
    private double salary;
    private Integer id;
    private String city;

    public Employee(String name, Integer age, double salary, Integer id, String city) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.id = id;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", id=" + id +
                ", city='" + city + '\'' +
                '}';
    }
    public String getEmployeeStatus(){
       return"Employee is being productive ";
    }
}
