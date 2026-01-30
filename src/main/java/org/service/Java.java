package org.service;

public class Java implements Icourse{
    public Java(){
        System.out.println("Java bean is created");
    }
    @Override
    public  Boolean getCourse(int amount){
        System.out.println("the Java course amount is "+amount);
        return true;
    }
}
