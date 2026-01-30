package org.service;

public class React implements Icourse {
    public React() {
        System.out.println("React bean is created");
    }
    @Override
    public  Boolean getCourse(int amount){
        System.out.println("the React course amount is "+amount);
        return true;
    }

}
