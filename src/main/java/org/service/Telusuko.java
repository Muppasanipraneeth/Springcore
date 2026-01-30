package org.service;

import org.springframework.stereotype.Component; // Assuming you might want to use annotations later

// @Component // You can use this for component scanning instead of XML bean definition
public class Telusuko {
    private Icourse course; // Spring will inject an Icourse here

    // Setter for dependency injection (Spring calls this)
    public void setCourse(Icourse course) {
        System.out.println("Telusuko's setCourse method called by Spring.");
        this.course = course;
    }

    public void teach(int amount) {
        System.out.println("Telusuko is teaching...");
        if (course != null) {
            course.getCourse(amount); // Delegate to the injected course
            System.out.println("Course taught by Telusuko is available: " + course.getCourse(amount));
        } else {
            System.out.println("Telusuko has no course to teach.");
        }
    }
}